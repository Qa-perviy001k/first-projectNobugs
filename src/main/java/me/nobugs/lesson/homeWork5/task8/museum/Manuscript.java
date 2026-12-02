package me.nobugs.lesson.homeWork5.task8.museum;

public class Manuscript extends Exhibit implements HumidityControlled {
    @Override
    void showCharacteristic() {
        System.out.println("Лог: манускрипт требует контролируемой влажности");
    }

    @Override
    public void Humidity() {
        System.out.println("Лог: регулируем влажность");
    }
}
