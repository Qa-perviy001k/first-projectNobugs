package me.nobugs.lesson.homeWork3.task5;

public class GameSettings {
    static int maxPlayers;
    final String gameName;
    int currentPlayers;

    GameSettings(String someGameName, int someCurrentPlayers) {
        this.gameName = someGameName;
        this.currentPlayers = someCurrentPlayers;
    }

    static void setMaxPlayers(int newMaxPlayers) {
        maxPlayers = newMaxPlayers;
    }

    void addPlayer() {
        if (currentPlayers < maxPlayers) {
            currentPlayers++;
        }
    }

        void printGamesStatus() {
            System.out.println("Название игры: " + this.gameName + "\nТекущее количество игроков: " + this.currentPlayers + "\nМаксимальное количество игроков: " + maxPlayers);

        }
    }

