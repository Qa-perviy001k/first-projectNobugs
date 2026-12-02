package me.nobugs.lesson.homeWork5.task8.museum;

/**
 *
 * Музей
 * Условие:
 * В музее выставлен экспонат.
 * У каждого экспоната своя история и условия хранения.
 * Примеры:
 * Манускрипт — требует контролируемой влажности
 * Скульптура — нуждается в реставрации
 * Нужно создать систему, которая управляет экспонатом и предоставляет информацию о нём.
 *
 * Сущности, свойства, действия:
 * Музей
 * Свойства - нет
 * Действия - метод уход за экспонатами
 * Экспонат
 * Свойства - сам экспонат
 * Действия - добавить, удалить, провести обслуживание экспонатов
 * Манускрипт
 * Свойства - нету
 * Действия - Проверить влажность
 * Скульптура
 * Свойства - нету
 * Действия - реставривривать скульптуру
 *
 *
 *
 *
 */




public class Main {
    public static void main(String[] args) {
        Museum museum = new Museum();
        Manuscript manuscript = new Manuscript();

        museum.addExhibit(manuscript);
        manuscript.showCharacteristic();
        manuscript.Humidity();
        museum.removeExhibit();

        Sculpture sculpture = new Sculpture();
        museum.addExhibit(sculpture);
        sculpture.showCharacteristic();
        sculpture.commandRestorable();




    }
}
