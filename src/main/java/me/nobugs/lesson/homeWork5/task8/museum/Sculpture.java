package me.nobugs.lesson.homeWork5.task8.museum;

public class Sculpture extends Exhibit implements Restorable {
    @Override
    void showCharacteristic() {
        System.out.println("Лог: скульптура нуждается в реставрации");
    }

    @Override
    public void commandRestorable() {
        System.out.println("Лог: делаем реставрацию скульптуры");
    }
}
