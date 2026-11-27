package service;

import model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class StudentService {


    private Student student;
    @Autowired
    public StudentService(Student student) {
        this.student = student;
    }

    public void displayStudent(){
        System.out.println("Student ID = "+(student.getStudentID()));
        System.out.println("Name ="+ (student.getName()));
        System.out.println("Email = "+(student.getEmail()));

        System.out.println("\n--- Address Details ---");
        System.out.println("House No: " + student.getAddress().getHouseNo());
        System.out.println("Street: " + student.getAddress().getStreet());
        System.out.println("City: " + student.getAddress().getCity());
        System.out.println("Pincode: " + student.getAddress().getPincode());


        System.out.println("\n--- Department Details ---");
        System.out.println("Department ID: " + student.getDepartment().getDepartmentID());
        System.out.println("Department Name: " + student.getDepartment().getDepartmentName());
        System.out.println("HOD: " + student.getDepartment().getHodName());
    }
}
