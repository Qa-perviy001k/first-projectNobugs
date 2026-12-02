package me.nobugs.lesson.homeWork5.task6.botanicalGarden;

public class BotanicalGarden {
    private Plant plant;

    public void addPlant(Plant plant) {
        if (this.plant != null) {
            System.out.println("Ошибка: удалите действующее растение! ");
        } else {
            this.plant = plant;
            System.out.println("Лог: растение добавлено! " + this.plant);
        }
    }

    public void removePlant() {
        if (this.plant == null) {
            System.out.println("Ошибка: у вас и так нет растения! ");
        } else {
            System.out.println("Лог: растение успешно удалено! " + plant);
            this.plant = null;
        }
    }

    public void giveCommandCare() {
        if (plant == null) {
            System.out.println("Ошибка: растение не добавлено! ");
        } else {
            this.plant.care();
        }
    }
}
