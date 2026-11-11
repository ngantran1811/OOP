package Module3_4.Task3;
import java.io.Serializable;

public class Enrollment implements Serializable{
    private Student student;
    private Course course;
    private String enrollmentDate;

    public Enrollment(Student student, Course course, String enrollmentDate) {
        this.student = student;
        this.course = course;
        this.enrollmentDate = enrollmentDate;
    }
    //getter
    public Student getStudent() { 
        return student; 
    }
    public Course getCourse() {
        return course; 
    }
    public String getEnrollmentDate() { 
        return enrollmentDate; 
    }

    @Override
    public String toString() {
        return "Enrollment = {\n  " + student + ",\n  " + course + ",\n  date='" + enrollmentDate + "'\n}";
    }
    
}
