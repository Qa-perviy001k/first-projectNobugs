package me.nobugs.lesson.practice_1;

public class HelloWorld {

    static int a = 1;

    public static void main(String[] args) {
        System.out.println("Привет, мир!");
        System.out.println("Это Саша!");
        System.out.println(1 + 2);
        System.out.println(3 * 5);
        System.out.println("В поле а хранится: " + a);
        int sum1 = sum(1,2);
        System.out.println("Результат сложения: " + sum1);
        int multiplay1 = multiplay(5,5);
        System.out.println("Результат умножения: " + multiplay1);
        int subs1 = substruct(10,3);
        System.out.println("Результат вычитания: " + subs1);
        double div1 = division(10,3);
        System.out.println("Результат деления: " + div1);

    }

    public static int sum(int x, int y) {
        return x + y;
    }

    public static int multiplay(int p, int k) {
        int mult = p * k;
        return mult;
    }

    public static int substruct(int g, int l) {
        return g - l;
    }

    public static double division(int s, int h) {
        return (double) s / h;
    }

}
