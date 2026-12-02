package me.nobugs.lesson.practice_5.task_5;

public class PetSystem {
    private Pet pet;

    public void addPet(Pet pet) {
        this.pet = pet;
        System.out.println("Лог: добавили животное!");
    }

    public void feedPet() {
        this.pet.eat();
        System.out.println("Лог: покормили животное!");
    }

    public void forcePetToPlay() {
        if (this.pet instanceof Playable) {
            Playable playablePet = (Playable) this.pet;
            playablePet.play();
        } else {
            System.out.println("Ошибка: Животное не играет!");
        }
    }

    public void forcePetToWalk() {
        if (this.pet instanceof Walkable) {
            Walkable walkablePet = (Walkable) this.pet;
            walkablePet.walk();
        } else {
            System.out.println("Ошибка: Животное не гуляет!");
        }
    }
}
