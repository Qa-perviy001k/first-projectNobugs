package me.nobugs.lesson.homeWork5.task7.amusementPark;

public class AmusementPark {
    private Attraction attraction;

    public void addAttraction(Attraction attraction) {
        if (this.attraction != null) {
            System.out.println("Ошибка: удалите действующий аттракцион!");
        } else {
            this.attraction = attraction;
            System.out.println("Лог: аттракцион успешно добавлен " + this.attraction);
        }
    }

    public void dellAttraction() {
        if (this.attraction == null) {
            System.out.println("Ошибка: у вас и так нет аттракциона!");
        } else {
            System.out.println("Лог: аттракцион удален! " + attraction);
            this.attraction = null;
        }
    }

    public void giveCommandService() {
        if (this.attraction == null) {
            System.out.println("Ошибка: аттракцион не добавлен!");
        } else {
            this.attraction.service();
        }
    }
}
