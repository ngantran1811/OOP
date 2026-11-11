package Module3_4.Task3;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class Main {
    public static void main(String[] args) {
        String fileName = "enrollments.ser";

        // instances of Student, Course, and Enrollment
        Student student = new Student(101, "Miko", 20);
        Course course = new Course("ABC123", "OOP", "Matti");
        Enrollment enrollment = new Enrollment(student, course, "11-11-2026");

        // serialize and save the Enrollment instance
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(fileName))) {

            out.writeObject(enrollment);
            System.out.println("The enrollment serialized and saved to " + fileName);

        } catch (IOException e) {

            System.err.println("Error: " + e);
        }

        // deserialize and print the Enrollment instance
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(fileName))) {
            Enrollment deserializedEnrollment = (Enrollment) in.readObject();
            
            System.out.println("Deserialized Enrollment Information:");
            System.out.println(deserializedEnrollment);


        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error:" + e);
        }
    }
}