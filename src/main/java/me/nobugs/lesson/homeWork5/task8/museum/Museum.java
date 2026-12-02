package me.nobugs.lesson.homeWork5.task8.museum;

public class Museum {
    private Exhibit exhibit;

    public void addExhibit(Exhibit exhibit) {
        if (this.exhibit != null) {
            System.out.println("Ошибка: сначала удалите действующий экспонат!");
        } else {
            this.exhibit = exhibit;
            System.out.println(STR."Лог: экспонат успешно добавлен! \{this.exhibit}");
        }
    }

    public void removeExhibit() {
        if (this.exhibit == null) {
            System.out.println("Ошибка: экспонат уже удален!");
        } else {
            System.out.println(STR."Лог: экспонат успешно удален: \{exhibit}");
            this.exhibit = null;
        }
    }

    public void checkHumidity(HumidityControlled manuscript) {
        manuscript.Humidity();
    }

    public void commandRestoration(Restorable sculpture) {
        sculpture.commandRestorable();
    }
}
