package me.nobugs.lesson.homeWork5.task7.amusementPark;


import me.nobugs.lesson.homeWork5.task6.botanicalGarden.Cactus;

/**
 *7. Парк развлечений
 * Условие:
 * В парке есть аттракцион, каждый из которых предлагает свои ощущения и требует обслуживания.
 * Примеры:
 * Американские горки — проверка безопасности
 * Карусель — техническое обслуживание
 * Нужно создать систему, которая управляет аттракционом и выводит информацию для посетителей.
 *
 *
 * Cущности, свойства, действия:
 *
 * AmusementPark:
 * свойства: нету
 * действия: провести обслуживание аттракционов
 * Attraction
 * свойства: private Attraction attraction
 * действия: Добавить аттракцион, удалить, вывести методы обслуживание
 * RollerCoaster
 * свойства: нету
 * действия: метод провели тех обслуживание заменили ремни
 * Carousel:
 * свойств: нету
 * действия: метод провести проверку тех безопасности, проверить ремни и ставни
 *
 *
 *
 *
 *
 *
 */






public class Main {
    public static void main(String[] args) {

        AmusementPark amusementPark = new AmusementPark();
        Carousel carousel = new Carousel();

        amusementPark.addAttraction(carousel);
        amusementPark.giveCommandService();
        amusementPark.dellAttraction();

        RollerCoaster rollerCoaster = new RollerCoaster();
        amusementPark.addAttraction(rollerCoaster);
        amusementPark.giveCommandService();
        amusementPark.dellAttraction();

    }
}
