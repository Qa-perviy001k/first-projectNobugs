package homeWork12.complex_task5;

import me.nobugs.lesson.homeWork12.complex_task5.InventoryService;
import me.nobugs.lesson.homeWork12.complex_task5.OutOfStockException;
import me.nobugs.lesson.homeWork12.complex_task5.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class InventoryServiceTest {
    private InventoryService inventory;

    @BeforeEach
    void setUp() {
        inventory = new InventoryService();
        inventory.addProduct(new Product("Milk", 90, "Food"));
        inventory.addProduct(new Product("Phone", 20000, "Tech"));
    }

    @Test
    void addProductWhenOpen() {
        inventory.addProduct(new Product("Bread", 45, "Food"));
        assertEquals(2, inventory.getByCategory("Food").size());
    }

    @Test
    void addProductWhenClosedDoesNothing() {
        inventory.setInventoryOpen(false);
        inventory.addProduct(new Product("TV", 50000, "Tech"));
        assertEquals(1, inventory.getByCategory("Tech").size());
    }

    @Test
    void getProductTakesItFromStock() throws OutOfStockException {
        assertEquals("Phone", inventory.getProduct("Tech").getName());
        assertTrue(inventory.getByCategory("Tech").isEmpty());
    }

    @Test
    void getProductFromEmptyCategoryThrows() throws OutOfStockException {
        inventory.getProduct("Tech");
        assertThrows(OutOfStockException.class, () -> inventory.getProduct("Tech"));
        assertThrows(OutOfStockException.class, () -> inventory.getProduct("Toys"));
    }

    @Test
    void filterByPriceIncludesLowerBorders() {
        assertEquals(1, inventory.filterByPrice(90, 100).size());
    }

    @Test
    void filterByPriceIncludesUpperBorder() {
        assertEquals(1, inventory.filterByPrice(50, 90).size());
    }

    @Test
    void filterByPriceExcludesOutside() {
        assertTrue(inventory.filterByPrice(91, 100).isEmpty());
    }
}


