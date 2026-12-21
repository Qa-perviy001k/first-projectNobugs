package me.nobugs.lesson.homeWork11;

public class Task4 {
    public static void main(String[] args) {
        System.out.println(isPalindrome("null"));
    }
    public static boolean isPalindrome(String str) {
        String reversed = new StringBuilder(str).reverse().toString();
        return str.equals(reversed);
    }
}
