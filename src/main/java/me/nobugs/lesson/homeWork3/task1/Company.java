package me.nobugs.lesson.homeWork3.task1;

public class Company {
    static String companyName = "Apple";
    final int employeeID;
    String employeeName;

    Company(int someEmployeeID, String someEmployeeName) {
        this.employeeID = someEmployeeID;
        this.employeeName = someEmployeeName;
    }

    String getEmployeeName() {
        return this.employeeName;
    }

    void setEmployeeName(String someEmployeeName) {
        this.employeeName = someEmployeeName;
    }

    static void printCompanyName() {
        System.out.println("Название компании: " + companyName);
    }

}
