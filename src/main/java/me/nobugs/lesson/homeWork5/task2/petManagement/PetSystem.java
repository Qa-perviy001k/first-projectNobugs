package me.nobugs.lesson.homeWork5.task2.petManagement;

public class PetSystem {
    private Pet pet;

    public void addPet(Pet pet) {
        this.pet = pet;
        System.out.println("Лог: питомец добавлен!");
    }

    public void deletePet(Pet pet) {
        this.pet = null;
        System.out.println("Лог: питомец удален!");
    }

    public void feedPet() {
        this.pet.eat();
        System.out.println("Лог: покормили питомца!");
    }

    public void forcePetToPlay() {
        if (this.pet instanceof Playable) {
            Playable playablePet = (Playable) this.pet;
            playablePet.play();
        } else {
            System.out.println("Ошибка: питомец не играет!");
        }
    }


        public void forcePetToWalk() {
        if (this.pet instanceof Walkable) {
            Walkable walkablePet = (Walkable) this.pet;
            walkablePet.walk();
        } else {
            System.out.println("Ошибка: питомец не гуляет!");
        }
    }


}
