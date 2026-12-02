package me.nobugs.lesson.homeWork3.task5;

public class Main {
    public static void main(String[] args) {
        GameSettings game1 = new GameSettings("Шахматы",2);
        GameSettings game2 = new GameSettings("Дурак",5);

        GameSettings.setMaxPlayers(15);
        game2.printGamesStatus();
        game2.addPlayer();
        game2.printGamesStatus();

    }
}
