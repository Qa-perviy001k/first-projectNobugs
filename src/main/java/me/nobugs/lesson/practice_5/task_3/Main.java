package me.nobugs.lesson.practice_5.task_3;

/*
Ваша задача - спроектировать систему которая управляет заказом с товарами

Шаг 1: Зафиксировать условия

Два типа товаров:
Digital Product (fileSize field)
Physical Product (weight field)

Два типа скидок:
Percentage Discount (percentage)
Fixed Discount (fixSum)

 Шаг 2: Пример испольозования

 создать заказ
 положить в заказ1 товар1
 положить в заказ1  [ товар2, товар3]
 применить скидку на 10$ к заказу1
 посчитать сумму к оплате заказа1


 Вопросы:
 1) В заказе может быть несколько товаров? = Да
 2) Как мы добавляяем товары в заказ? По одному или несколько (и так и так)
 3) Скидка применяется к товару или заказу? К заказу
 4) Можем ли мы применять несколько скидок к заказу? Да
 5) Считамем ли мы в заказе общую сумму? Да
 6) Какие поля/ свойства есть у любого товара? Цена, название

 Шаг 3: проектирование классов и связей

 1) сущности, свойства, связи
 - Product (price, title) - сущность-маркер
 - DigitalProduct(fileSize) extends Product
 - PhysicalProduct(weight) extends Product

 - Discountable (method discount())
 - PercentageDiscount(percentage) полиморфизм, переопределение  discount()
 - FixedDiscount(fixSum) полиморфизм, переопределение discount()

 - Order (содержит products, содержит discounts) - композиция
 - method calculateTotalPrice()

 Шаг 4: Реализация программы
 Наследование - наследование
 Полиморфизм - интерфейс
 Композиция - поля
 Структура данных - JCF (быстрое получения дсотупа - массив, добавление/удаление - список)

 Шаг 5: Подведение итогов реализации и предложения по будущему улучшению

 */


import java.util.List;

public class Main {
    public static void main(String[] args) {

        Order order = new Order();
        order.addProduct(new DigitalProduct("Лекция", 30,30));
        order.addProducts(List.of(new PhysicalProduct("Яблоко", 10, 100),
                new DigitalProduct("Песня", 5,3)));
        order.addDiscount(new PercentageDiscount(20));
        order.addDiscount(new FixedDiscount(10));
        System.out.println(order.calculateTotalPrice());

    }

}
