package me.nobugs.lesson.homeWork3.task1;

public class Main {
    public static void main(String[] args) {
        Company c = new Company(20,"Виктор");
        Company c1 = new Company(20,"Григорий");

        Company.printCompanyName();
        Company.companyName = "Мвидео";
        Company.printCompanyName();
    }

}
