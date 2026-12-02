package me.nobugs.lesson.homeWork3.task4;

public class University {
    static String universityName = "Harvard";
    final int studentID;
    String studentName;

    University(int someStudentID, String someStudentName) {
        this.studentID = someStudentID;
        this.studentName = someStudentName;
    }

    static void changeUniversityName(String newName) {
        universityName = newName;
    }

    String getStudentName() {
        return this.studentName;
    }

    void printInfo() {
        System.out.println("ID студента: " + this.studentID + "\nИмя студента: " + this.studentName + "\nНазвание университета: " + universityName);
    }
}
