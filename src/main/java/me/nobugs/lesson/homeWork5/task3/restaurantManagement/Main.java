package me.nobugs.lesson.homeWork5.task3.restaurantManagement;

/**
 * 3. Управление рестораном
 * Условие:
 * В меню ресторана добавляется блюдо.
 * У каждого блюда свои параметры отображения:
 * Горячее блюдо — с температурой
 * Напиток — с объёмом
 * Нужно спроектировать систему, в которой можно добавлять блюда и выводить их описание с учётом характеристик.
 *
 *
 * Сущности: ресторанМеню, блюдо (горячее блюдо, напиток)
 * Блюдо - нет свойств
 * показать характеристики
 * подтипы блюд - наследование
 * горячее блюдо - температура
 * показать характеристики (температура)
 * напиток (объем)
 * показать характеристики (объем)
 * ресторан - блюдо
 * обновить блюдо
 * показать меню
 *
 *
 *
 *
 *
 *
 */



public class Main {
    public static void main(String[] args) {
        RestaurantMenu menu = new RestaurantMenu();

        HotDish steak = new HotDish(200);
        menu.addDish(steak);
        menu.showCharacteristics();

        Drink cola = new Drink(400);
        menu.addDish(cola);
        menu.showCharacteristics();


    }
}
