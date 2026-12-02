package me.nobugs.lesson.practice_7.user_monitor;

public class Main {
    public static void main(String[] args) {
        UserMonitor userMonitor = new UserMonitor();

        userMonitor.addNewSession("1111");
        userMonitor.addNewSession("122");
        userMonitor.addNewSession("1111");
        userMonitor.addNewSession("1111");
        userMonitor.addNewSession("145");
        userMonitor.addNewSession("145");
        userMonitor.addNewSession("146");
        userMonitor.addNewSession("122");
        userMonitor.addNewSession("145");

        userMonitor.printSessions();

    }
}
