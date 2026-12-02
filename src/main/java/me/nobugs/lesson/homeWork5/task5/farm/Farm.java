package me.nobugs.lesson.homeWork5.task5.farm;

public class Farm {
    private Animal animal;

    public void addAnimal(Animal animal) {
        if (animal == null) {
            System.out.println("Ошибка: передано пустое поле!");
            return;
        }
        System.out.println();
        if (this.animal != null) {
            System.out.println("Ошибка: удалите предыдущее животное!");
        } else {
            this.animal = animal;
            System.out.println("Лог: Животное добавлено! " + this.animal);
        }
    }

    public void deleteAnimal() {
        if (this.animal == null) {
            System.out.println("Ошибка: и так нет животного!");
        } else {
            System.out.println("Лог: Животное удалено! " + animal);
            this.animal = null;
        }
    }

    public void makeEat() {
        this.animal.makeEat();
        System.out.println("Лог: кормим животное! " + this.animal);
    }


    public void forceEggLaying() {
        if (this.animal instanceof EggLaying) {
            EggLaying eggLayingAnimal = (EggLaying) this.animal;
            eggLayingAnimal.laysEggs();
        } else {
            System.out.println("Лог: животное не несет яйца!");
        }
    }

    public void forceMilk() {
        if (this.animal instanceof Milkable) {
            Milkable milkableAnimal = (Milkable) this.animal;
            milkableAnimal.extractMilk();
        } else {
            System.out.println("Лог: животное не дает молоко!");
        }
    }
}

