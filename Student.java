/**
 * simple class student to store data of everything related to student
 */
public class Student {
    private String name;
    private String id;
    private String email;
    private String course;
    private double gpa;
    
    // Constructor
    public Student(String name, String id, String email, String course, double gpa) {
        this.name = name;
        this.id = id;
        this.email = email;
        this.course = course;
        this.gpa = gpa;
    }
    
    // Getter methods
    public String getName() { return name; }
    public String getId() { return id; }
    public String getEmail() { return email; }
    public String getCourse() { return course; }
    public double getGpa() { return gpa; }
    
    // Setter methods
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setCourse(String course) { this.course = course; }
    public void setGpa(double gpa) { this.gpa = gpa; }
    
    // Convert student to string for file storage
    public String toFileString() {
        return id + "," + name + "," + email + "," + course + "," + gpa;
    }
    
    // Create student from file string
    public static Student fromFileString(String line) {
        String[] parts = line.split(",");
        return new Student(parts[1], parts[0], parts[2], parts[3], Double.parseDouble(parts[4]));
    }
    
    // Display student info
    @Override
    public String toString() {
        return String.format("ID: %s | Name: %s | Email: %s | Course: %s | GPA: %.2f", 
                            id, name, email, course, gpa);
    }
}
