package me.nobugs.lesson.practice_4.solvers;

import me.nobugs.lesson.practice_4.Season;

public class SwitchTaskSolver {
    public static void main(String[] args) {

        // Проверка метода возвращающего день недели по числу
        System.out.println(dayofWeek(2));
        System.out.println(dayofWeek(11));

        // Проверка метода по описанию сезона
        System.out.println(describeSeason(Season.WINTER));
        System.out.println(describeSeason(Season.AUTUMN));
    }
    public static String dayofWeek(int day) {
        String dayofWeek = "";

        switch (day) {
            case 1:
                dayofWeek = "Понедельник";
                break;
            case 2:
                dayofWeek = "Вторник";
                break;
            case 3:
                dayofWeek = "Среда";
                break;
            case 4:
                dayofWeek = "Четверг";
                break;
            case 5:
                dayofWeek = "Пятница";
                break;
            case 6:
                dayofWeek = "Суббота";
                break;
            case 7:
                dayofWeek = "Воскресенье";
                break;
            default:
                dayofWeek = "Несуществующий день недели";
        }
        return dayofWeek;
    }

    public static String describeSeason(Season season) {
        String description = "";
        switch (season) {
            case WINTER -> description = "Зима - холодно и снежно.";
            case SUMMER -> description = "Лето - жарко.";
            case SPING -> description = "Весна - все цветет.";
            case AUTUMN -> description = "Осень - Дождь.";
        }
        return description;
    }
}
