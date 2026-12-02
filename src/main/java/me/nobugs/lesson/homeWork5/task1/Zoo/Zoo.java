package me.nobugs.lesson.homeWork5.task1.Zoo;

public class Zoo {
    private Animal animal;

    public void addAnimal(Animal animal) {
        System.out.println("Животное: " + animal + " успешно добавлено");
        this.animal = animal;
    }

    public void giveCommandAnimal() {
        if (animal == null) {
            System.out.println("Животное не добавлено!");
        }else{
            this.animal.makeSound();
            this.animal.act();
        }
    }

    public void removeAnimal(Animal animal) {
        System.out.println("Животное: " + animal + " успешно удалено");
        System.out.println();
        this.animal = null;
    }
}
