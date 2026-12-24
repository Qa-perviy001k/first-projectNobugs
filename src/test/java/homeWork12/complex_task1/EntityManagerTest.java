package homeWork12.complex_task1;

import me.nobugs.lesson.homeWork12.complex_task1.Entity;
import me.nobugs.lesson.homeWork12.complex_task1.EntityManager;
import me.nobugs.lesson.homeWork12.complex_task1.Student;
import me.nobugs.lesson.homeWork12.complex_task2.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Тейст кейсы
 *
 *  Добавление элементов:
 *   добавить 1 элемент в пустой менеджер
 *   добавить 1 элемент в НЕпустой менеджер
 *   добавить 1 элемент несколькими потоками (проверка интеграция)
 */



public class EntityManagerTest {

    private EntityManager<Entity> manager;
    private Entity anna;

    @BeforeEach
    void SetUP() {
        manager = new EntityManager<>();
        anna = new Entity("Anna", 25, true) {
        };
        manager.add(anna);
        manager.add(new Entity("Oleg", 40, false) {
        });
        manager.add(new Entity("Ivan", 18, true) {
        });
    }

    @Test
    public void addAddsAllEntities() {
        assertEquals(3, manager.getAll().size());
        assertTrue(manager.getAll().contains(anna));
    }

    @Test
    void removeDeletesEntity() {
        assertTrue(manager.remove(anna));
        assertEquals(2, manager.getAll().size());
        assertFalse(manager.getAll().contains(anna));
    }

    @Test
    void secondRemoveReturnsFalse() {
        manager.remove(anna);
        assertFalse(manager.remove(anna));
    }

    @Test
    void getAllReturnsCopyThatCannotBeChanged() {
        List<Entity> copy = manager.getAll();
        assertThrows(UnsupportedOperationException.class, () -> copy.add(anna));
    }

    @Test
    void copyDoesNotChangeAfterManagerChanges() {
        List<Entity> copy = manager.getAll();
        manager.add(new Entity("Petr", 30, true) {
        });
        assertEquals(3, copy.size());
    }

    @Test
    void filterByNameIgnoreCase() {
        assertEquals(1, manager.filterByName("Anna").size());
        assertEquals(1, manager.filterByName("anna").size());
        assertEquals(1, manager.filterByName("ANNA").size());
    }

    @Test
    void filterByActiveWorksForTrueAndFalse() {
        assertEquals(2, manager.filterByActive(true).size());
        assertEquals(1, manager.filterByActive(false).size());
    }

    @Test
    void addIsThreadSafe() throws InterruptedException {
        EntityManager<Entity> shared = new EntityManager<>();
        Runnable work = () -> {
            for (int i = 0; i < 1000; i++) {
                shared.add(new Entity("U" + i, 20, true) {
                });
            }
        };
        Thread first = new Thread(work);
        Thread second = new Thread(work);
        first.start();
        second.start();
        first.join();
        second.join();
        assertEquals(2000, shared.getAll().size());
    }
}
