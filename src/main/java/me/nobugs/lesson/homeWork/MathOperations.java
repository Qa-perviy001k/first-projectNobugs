package me.nobugs.lesson.homeWork;

public class MathOperations {
    public static void main(String[] args) {
        int sum1 = sum(5, 3);
        System.out.println("Сумма двух чисел: " + sum1);

        int sub = subtract(5, 3);
        System.out.println("Разница двух чисел: " + sub);

        int multi = multiply(5, 3);
        System.out.println("Произведение двух чисел: " + multi);

        double div = divide(5, 3);
        System.out.println("Деление двух чисел: " + div);

        int max = findMax(1, 5);
        System.out.println("Максимальное из двух числе: " + max);

        int dif = difference(5,3);
        System.out.println("Разница из двух чисел: " + dif);

        int squ = squareArea(2 * 2);
        System.out.println("Площадь квадрата: " + squ);

        int squarePer = squarePerimeter(19);
        System.out.println("Периметр квадрата: " + squarePer);

        double convertSecondToMin = convertSecondToMinutes(120);
        System.out.println("Секунды в минутах: " + convertSecondToMin);

        double averageSped = averageSpeed(10,0.5);
        System.out.println("Средняя скорость: " + averageSped);

        double findHypo = findHypotenuse(5,3);
        System.out.println("Гипотенуза: " + findHypo);

        double findHypo2 = findHypotenuse(6,5);
        System.out.println("Гипотенуза2: " + findHypo2);

        double circleCircum = circleCircumference(5);
        System.out.println("Длина окружности: " + circleCircum);

        double calculatePer = calculatePercentage(200,25);
        System.out.println("Процент от общего числа: " + calculatePer);

        double celsiusToFahr = celsiusToFahrenheit(50);
        System.out.println("Перевод в фаренгейнты: " + celsiusToFahr);

        double fahrenheitToCel = fahrenheitToCelsius(20);
        System.out.println("Перевод в цельсии " + fahrenheitToCel);





    }


    public static int sum(int x, int y) {
        return x + y;
    }

    public static int subtract(int x, int y) {
        return x - y;
    }

    public static int multiply(int x, int y) {
        return x * y;
    }

    public static double divide(int x, int y) {
        return (double) x / y;
    }

    public static int findMax(int x, int y) {
        return Math.max(x, y);
    }

    public static int difference(int x, int y) {
        return Math.abs(x - y);
    }

    public static int squareArea(int side) {
        return side * side;
    }

    public static int squarePerimeter(int side) {
        return 4 * side;
    }

    public static double convertSecondToMinutes(int seconds) {
        return (double) seconds / 60.0;
    }

    public static double averageSpeed(double distance,double time) {
        return (distance / time);
    }

    public static double findHypotenuse(double a, double b) {
        return Math.hypot(a,b);
    }

    public static double circleCircumference(double radius) {
        return 2 * Math.PI * radius;
    }

    public static double calculatePercentage(double total,double part) {
        return (part * 100.0) / total;
    }

    public static double celsiusToFahrenheit(double c) {
        return (c * 9.0 / 5.0) + 32.0;

    }

    public static double fahrenheitToCelsius(double f) {
        return (f - 32) * 5. / 9.0;
    }
}




