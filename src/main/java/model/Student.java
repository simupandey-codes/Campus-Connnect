package model;

public class Student {
    private int studentID;
    private String name;
    private String email;
    private Address address;
    private Department department;

    public Student(int studentID, String name, String email, Address address,Department department) {
        this.studentID = studentID;
        this.name = name;
        this.email = email;
        this.department = department;
        this.address = address;
    }

    public int getStudentID() {
        return studentID;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public Department getDepartment() {
        return department;
    }

    public Address getAddress() {
        return address;
    }
}
