package me.nobugs.lesson.lessonObjectJava;

public class Student {


    int age;
    String name;
    public Student(int someAge,String someName){

        age = someAge;
        name = someName;

    }

    public static void main(String[] args) {
        Student student = new Student(18, "Петя");


        System.out.println(student.name);

    }


}