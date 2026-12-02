package me.nobugs.lesson.practice_5.task_6;

public class RestaurantMenu {
    private Dish dish;

    public void addDish(Dish dish) {
        System.out.println("Лог: Блюдо добавлено!");
        this.dish = dish;
    }

    public void showCharacteristics() {
        this.dish.ShowCharacteristics();
        System.out.println("Лог: Характеристики показаны!");
    }
}
