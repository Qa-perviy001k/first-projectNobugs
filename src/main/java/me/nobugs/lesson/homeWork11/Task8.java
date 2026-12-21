package me.nobugs.lesson.homeWork11;

import com.fasterxml.jackson.databind.deser.DataFormatReaders;

public class Task8 {
    public static void main(String[] args) {
        double a = 0.1 * 3;
        double b = 0.3;
        if (java.lang.Math.abs(a - b) < 1e-9) {
            System.out.println("Equal");
        } else {
            System.out.println("Not Equal");
        }
    }
}
