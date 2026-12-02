package me.nobugs.lesson.homeWork5.task2.petManagement;
/**
 *
 * Управление домашними питомцами
 * Условие:
 * В системе может быть один домашний питомец, у каждого вида свои особенности ухода.
 * Примеры:
 * Собака гуляет и ест сухой корм
 * Кошка играет и ест влажный корм
 * Нужно спроектировать систему, которая позволяет взаимодействовать с любым питомцем с учётом его особенностей.
 *
 *
 * Сущности: petSystem, питомец, собака, кошка
 *
 * Свойства, действия, связи:
 * petSystem - нет свойств, покормить, гулять, играть, добавить
 * питомец - метод покормить.
 * Собака - Гуляет, ест
 * Кошка - Играет, ест
 *
 *
 *
 *
 *
 *
 *
 */

public class Main {
    public static void main(String[] args) {

        Dog dog = new Dog();
        PetSystem pet = new PetSystem();
        pet.addPet(dog);
        pet.feedPet();
        pet.forcePetToPlay();
        pet.forcePetToWalk();
        pet.deletePet(dog);

        Cat cat = new Cat();
        pet.addPet(cat);
        pet.feedPet();
        pet.forcePetToWalk();
        pet.forcePetToPlay();
        pet.deletePet(cat);



    }

}
