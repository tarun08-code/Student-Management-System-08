import java.util.*;
import java.io.*;

/**
 * simple console application to manage student data
 */
public class StudentManagementSystem {
    private ArrayList<Student> students;
    private Scanner scanner;
    private final String FILE_NAME = "students.txt";
    
    public StudentManagementSystem() {
        students = new ArrayList<>();
        scanner = new Scanner(System.in);
        loadStudentsFromFile();
    }
    
    public static void main(String[] args) {
        StudentManagementSystem sms = new StudentManagementSystem();
        sms.showMenu();
    }
    
    // Display main menu
    public void showMenu() {
        System.out.println("\n========================================");
        System.out.println("    STUDENT MANAGEMENT SYSTEM");
        System.out.println("========================================");
        
        while (true) {
            System.out.println("\n--- MAIN MENU ---");
            System.out.println("1. Add New Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Show Statistics");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            
            int choice = getIntInput();
            
            switch (choice) {
                case 1: addStudent(); break;
                case 2: viewAllStudents(); break;
                case 3: searchStudent(); break;
                case 4: updateStudent(); break;
                case 5: deleteStudent(); break;
                case 6: showStatistics(); break;
                case 0: 
                    saveStudentsToFile();
                    System.out.println("Thank you for using Student Management System!");
                    return;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
    
    // Add new student
    private void addStudent() {
        System.out.println("\n--- ADD NEW STUDENT ---");
        
        System.out.print("Enter Student ID: ");
        String id = scanner.nextLine();
        
        // Check if ID already exists
        if (findStudentById(id) != null) {
            System.out.println("Student with ID " + id + " already exists!");
            return;
        }
        
        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter Email: ");
        String email = scanner.nextLine();
        
        System.out.print("Enter Course: ");
        String course = scanner.nextLine();
        
        System.out.print("Enter GPA (0.0 - 4.0): ");
        double gpa = getDoubleInput();
        
        if (gpa < 0.0 || gpa > 4.0) {
            System.out.println("Invalid GPA! Must be between 0.0 and 4.0");
            return;
        }
        
        Student student = new Student(name, id, email, course, gpa);
        students.add(student);
        saveStudentsToFile();
        
        System.out.println("✓ Student added successfully!");
    }
    
    // View all students
    private void viewAllStudents() {
        System.out.println("\n--- ALL STUDENTS ---");
        
        if (students.isEmpty()) {
            System.out.println("No students found!");
            return;
        }
        
        System.out.printf("%-10s %-20s %-25s %-15s %-6s%n", 
                         "ID", "Name", "Email", "Course", "GPA");
        System.out.println("--------------------------------------------------------------------------------");
        
        for (Student student : students) {
            System.out.printf("%-10s %-20s %-25s %-15s %.2f%n",
                             student.getId(), student.getName(), student.getEmail(), 
                             student.getCourse(), student.getGpa());
        }
        
        System.out.println("\nTotal Students: " + students.size());
    }
    
    // Search student
    private void searchStudent() {
        System.out.println("\n--- SEARCH STUDENT ---");
        System.out.println("1. Search by ID");
        System.out.println("2. Search by Name");
        System.out.print("Choose search type: ");
        
        int choice = getIntInput();
        
        switch (choice) {
            case 1:
                System.out.print("Enter Student ID: ");
                String id = scanner.nextLine();
                Student student = findStudentById(id);
                if (student != null) {
                    System.out.println("\nStudent Found:");
                    System.out.println(student);
                } else {
                    System.out.println("Student not found with ID: " + id);
                }
                break;
                
            case 2:
                System.out.print("Enter Student Name: ");
                String name = scanner.nextLine();
                ArrayList<Student> foundStudents = searchByName(name);
                if (!foundStudents.isEmpty()) {
                    System.out.println("\nStudents Found:");
                    for (Student s : foundStudents) {
                        System.out.println(s);
                    }
                } else {
                    System.out.println("No students found with name containing: " + name);
                }
                break;
                
            default:
                System.out.println("Invalid choice!");
        }
    }
    
    // Update student
    private void updateStudent() {
        System.out.println("\n--- UPDATE STUDENT ---");
        System.out.print("Enter Student ID to update: ");
        String id = scanner.nextLine();
        
        Student student = findStudentById(id);
        if (student == null) {
            System.out.println("Student not found with ID: " + id);
            return;
        }
        
        System.out.println("Current Info: " + student);
        System.out.println("\nEnter new information (press Enter to keep current value):");
        
        System.out.print("New Name (" + student.getName() + "): ");
        String name = scanner.nextLine();
        if (!name.trim().isEmpty()) {
            student.setName(name);
        }
        
        System.out.print("New Email (" + student.getEmail() + "): ");
        String email = scanner.nextLine();
        if (!email.trim().isEmpty()) {
            student.setEmail(email);
        }
        
        System.out.print("New Course (" + student.getCourse() + "): ");
        String course = scanner.nextLine();
        if (!course.trim().isEmpty()) {
            student.setCourse(course);
        }
        
        System.out.print("New GPA (" + student.getGpa() + "): ");
        String gpaStr = scanner.nextLine();
        if (!gpaStr.trim().isEmpty()) {
            try {
                double gpa = Double.parseDouble(gpaStr);
                if (gpa >= 0.0 && gpa <= 4.0) {
                    student.setGpa(gpa);
                } else {
                    System.out.println("Invalid GPA! Keeping current value.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid number! Keeping current GPA.");
            }
        }
        
        saveStudentsToFile();
        System.out.println("✓ Student updated successfully!");
    }
    
    // Delete student
    private void deleteStudent() {
        System.out.println("\n--- DELETE STUDENT ---");
        System.out.print("Enter Student ID to delete: ");
        String id = scanner.nextLine();
        
        Student student = findStudentById(id);
        if (student == null) {
            System.out.println("Student not found with ID: " + id);
            return;
        }
        
        System.out.println("Student to delete: " + student);
        System.out.print("Are you sure? (y/n): ");
        String confirm = scanner.nextLine();
        
        if (confirm.toLowerCase().startsWith("y")) {
            students.remove(student);
            saveStudentsToFile();
            System.out.println("✓ Student deleted successfully!");
        } else {
            System.out.println("Delete cancelled.");
        }
    }
    
    // Show statistics
    private void showStatistics() {
        System.out.println("\n--- STATISTICS ---");
        
        if (students.isEmpty()) {
            System.out.println("No students to show statistics!");
            return;
        }
        
        System.out.println("Total Students: " + students.size());
        
        // Calculate average GPA
        double totalGpa = 0;
        double highestGpa = 0;
        double lowestGpa = 4.0;
        String topStudent = "";
        
        HashMap<String, Integer> courseCount = new HashMap<>();
        
        for (Student student : students) {
            double gpa = student.getGpa();
            totalGpa += gpa;
            
            if (gpa > highestGpa) {
                highestGpa = gpa;
                topStudent = student.getName();
            }
            
            if (gpa < lowestGpa) {
                lowestGpa = gpa;
            }
            
            // Count students by course
            String course = student.getCourse();
            courseCount.put(course, courseCount.getOrDefault(course, 0) + 1);
        }
        
        double averageGpa = totalGpa / students.size();
        
        System.out.printf("Average GPA: %.2f%n", averageGpa);
        System.out.printf("Highest GPA: %.2f (by %s)%n", highestGpa, topStudent);
        System.out.printf("Lowest GPA: %.2f%n", lowestGpa);
        
        System.out.println("\nStudents by Course:");
        for (Map.Entry<String, Integer> entry : courseCount.entrySet()) {
            System.out.println("  " + entry.getKey() + ": " + entry.getValue() + " students");
        }
    }
    
    // Helper method to find student by ID
    private Student findStudentById(String id) {
        for (Student student : students) {
            if (student.getId().equals(id)) {
                return student;
            }
        }
        return null;
    }
    
    // Helper method to search students by name
    private ArrayList<Student> searchByName(String name) {
        ArrayList<Student> result = new ArrayList<>();
        for (Student student : students) {
            if (student.getName().toLowerCase().contains(name.toLowerCase())) {
                result.add(student);
            }
        }
        return result;
    }
    
    // Save students to file
    private void saveStudentsToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Student student : students) {
                writer.println(student.toFileString());
            }
        } catch (IOException e) {
            System.out.println("Error saving students to file: " + e.getMessage());
        }
    }
    
    // Load students from file
    private void loadStudentsFromFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    try {
                        Student student = Student.fromFileString(line);
                        students.add(student);
                    } catch (Exception e) {
                        System.out.println("Error reading student data: " + line);
                    }
                }
            }
            System.out.println("Loaded " + students.size() + " students from file.");
        } catch (FileNotFoundException e) {
            System.out.println("No existing student file found. Starting fresh.");
        } catch (IOException e) {
            System.out.println("Error loading students from file: " + e.getMessage());
        }
    }
    
    // Get integer input with error handling
    private int getIntInput() {
        while (true) {
            try {
                String input = scanner.nextLine();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }
    
    // Get double input with error handling
    private double getDoubleInput() {
        while (true) {
            try {
                String input = scanner.nextLine();
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }
}
