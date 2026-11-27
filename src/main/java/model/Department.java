package model;

public class Department {
    private int departmentID;
    private String departmentName;
    private String hodName;

    public Department( int departmentID, String departmentName,String hodName) {
        this.hodName = hodName;
        this.departmentName = departmentName;
        this.departmentID = departmentID;
    }

    public String getHodName() {
        return hodName;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public int getDepartmentID() {
        return departmentID;
    }
}
