package me.nobugs.lesson.homeWork5.task6.botanicalGarden;


/**
 *6. Ботанический сад
 * Условие:
 * В ботаническом саду содержится одно растение.
 * У разных растений — разные требования к уходу.
 * Примеры:
 * Орхидея — высокая влажность и тень
 * Кактус — много света, редкий полив
 * Нужно спроектировать систему, в которой можно добавить растение и обеспечить нужный уход.
 *
 *
 * Сущности:
 * БотаническийСад , растение, Орхидея и Кактус
 * Свойства, действия:
 * Ботанический сад
 * Свойства самое растение
 * Действие:
 * Добавить, удалить растение, метод уход за растением.
 * Растение
 * Свойства:
 * Нету
 * Действия:
 * Метод ухаживать за растением
 * Орхидея:
 * Свойств нет
 * Метод - требует высокую влажность и тень
 * Кактус:
 * Свойств нет
 * Метод - требует много света и редкий полив
 *
 *
 *
 *
 *
 */


public class Main {
    public static void main(String[] args) {
        BotanicalGarden botanicalGarden = new BotanicalGarden();
        Orchid orchid = new Orchid();
        botanicalGarden.addPlant(orchid);
        botanicalGarden.giveCommandCare();
        botanicalGarden.removePlant();


        Cactus cactus = new Cactus();
        botanicalGarden.addPlant(cactus);
        botanicalGarden.giveCommandCare();
    }
}
