package complex_tasks1;

import me.nobugs.lesson.homeWork12.complex_tasks1.Entity;
import me.nobugs.lesson.homeWork12.complex_tasks1.EntityManager;
import me.nobugs.lesson.homeWork12.complex_tasks1.Student;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Тейст кейсы
 *
 *  Добавление элементов:
 *   добавить 1 элемент в пустой менеджер
 *   добавить 1 элемент в НЕпустой менеджер
 *   добавить 1 элемент несколькими потоками (проверка интеграция)
 */



public class EntityManagerTest {
    @Test
    public void addEntityTest() {
        EntityManager<Student> manager = new EntityManager<>();

        int initialSize = manager.getAll().size();

        Student expectedStudent = new Student("Коля",17,true);
        Student expectedStudentNewObject = new Student("Коля",17,true);

        manager.add(expectedStudent);

        // добавить элемент
        // ожидание: он содержится в финальном списке
        // ожидание: то, что было добавлено, равно тому что мы передали
        // ожидание: добавлен 1 элемент

        // ожидание 1
        assertTrue(manager.getAll().contains(expectedStudent));

        // ожидание 2
        Student actualStudent = manager.getAll().getFirst();

        // сравнение как обьект
       // assertEquals(expectedStudentNewObject, actualStudent);

        // сравнить по полям
        assertEquals(expectedStudent.getAge(), actualStudent.getAge());
        assertEquals(expectedStudent.getName(), actualStudent.getName());
        assertEquals(expectedStudent.isActive(), actualStudent.isActive());

        // ожидание 3:
        assertEquals(initialSize + 1, manager.getAll().size());

    }
}
