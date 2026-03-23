import org.junit.Test;
import static org.junit.Assert.*;
import static org.mockito.Mockito.*;
import ee.ut.math.tvt.salessystem.dao.SalesSystemDAO;
import ee.ut.math.tvt.salessystem.dao.InMemorySalesSystemDAO;
import ee.ut.math.tvt.salessystem.dataobjects.SoldItem;
import ee.ut.math.tvt.salessystem.dataobjects.StockItem;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import ee.ut.math.tvt.salessystem.logic.ShoppingCart;


public class ShoppingCartGTAI {


    // Helper method to create a SoldItem instance for testing
    private SoldItem createSoldItem(long id, String name, double price, int quantity) {
        StockItem stockItem = new StockItem(id, name, "Description for " + name, price, 100);
        return new SoldItem(stockItem, quantity);
    }

    // --- Constructor Tests ---


	// --- Constructor Tests ---
	@Test
	public void ShoppingCartConstructorInitializationTest() {
	    // Using a concrete implementation
	    SalesSystemDAO dao = new InMemorySalesSystemDAO();
	    ShoppingCart cart = new ShoppingCart(dao);
	    assertNotNull(cart);
	    assertTrue(cart.getAll().isEmpty());
	}

	// --- Constructor Tests ---
	@Test
	public void AddItemSingleItemTest() {
	    // Using a concrete implementation
	    SalesSystemDAO dao = new InMemorySalesSystemDAO();
	    ShoppingCart cart = new ShoppingCart(dao);
	    SoldItem item = createSoldItem(1L, "Milk", 1.5, 2);
	    cart.addItem(item);
	    assertEquals(1, cart.getAll().size());
	    assertTrue(cart.getAll().contains(item));
	}

	// --- Constructor Tests ---
	@Test
	public void AddItemMultipleItemsTest() {
	    // Using a concrete implementation
	    SalesSystemDAO dao = new InMemorySalesSystemDAO();
	    ShoppingCart cart = new ShoppingCart(dao);
	    SoldItem item1 = createSoldItem(1L, "Milk", 1.5, 2);
	    SoldItem item2 = createSoldItem(2L, "Bread", 2.0, 1);
	    cart.addItem(item1);
	    cart.addItem(item2);
	    assertEquals(2, cart.getAll().size());
	    assertTrue(cart.getAll().contains(item1));
	    assertTrue(cart.getAll().contains(item2));
	}

	// --- Constructor Tests ---
	@Test
	public void GetAllEmptyCartTest() {
	    // Using a concrete implementation
	    SalesSystemDAO dao = new InMemorySalesSystemDAO();
	    ShoppingCart cart = new ShoppingCart(dao);
	    List<SoldItem> items = cart.getAll();
	    assertNotNull(items);
	    assertTrue(items.isEmpty());
	    // Verify it returns the actual internal list, not a copy
	    items.add(createSoldItem(1L, "Test", 1.0, 1));
	    // This confirms it's the same list
	    assertFalse(cart.getAll().isEmpty());
	}

	// --- Constructor Tests ---
	@Test
	public void GetAllWithItemsTest() {
	    // Using a concrete implementation
	    SalesSystemDAO dao = new InMemorySalesSystemDAO();
	    ShoppingCart cart = new ShoppingCart(dao);
	    SoldItem item1 = createSoldItem(1L, "Milk", 1.5, 2);
	    SoldItem item2 = createSoldItem(2L, "Bread", 2.0, 1);
	    cart.addItem(item1);
	    cart.addItem(item2);
	    List<SoldItem> items = cart.getAll();
	    assertEquals(2, items.size());
	    assertTrue(items.contains(item1));
	    assertTrue(items.contains(item2));
	}

	// --- Constructor Tests ---
	@Test
	public void CancelCurrentPurchaseEmptyCartTest() {
	    // Using a concrete implementation
	    SalesSystemDAO dao = new InMemorySalesSystemDAO();
	    ShoppingCart cart = new ShoppingCart(dao);
	    cart.cancelCurrentPurchase();
	    assertTrue(cart.getAll().isEmpty());
	}

	// --- Constructor Tests ---
	@Test
	public void CancelCurrentPurchaseWithItemsTest() {
	    // Using a concrete implementation
	    SalesSystemDAO dao = new InMemorySalesSystemDAO();
	    ShoppingCart cart = new ShoppingCart(dao);
	    cart.addItem(createSoldItem(1L, "Milk", 1.5, 2));
	    cart.addItem(createSoldItem(2L, "Bread", 2.0, 1));
	    // Ensure cart is not empty before canceling
	    assertFalse(cart.getAll().isEmpty());
	    cart.cancelCurrentPurchase();
	    assertTrue(cart.getAll().isEmpty());
	}

	// --- Constructor Tests ---
	@Test
	public void SubmitCurrentPurchaseEmptyCartTest() {
	    // Mocking for interaction verification
	    SalesSystemDAO dao = mock(SalesSystemDAO.class);
	    ShoppingCart cart = new ShoppingCart(dao);
	    cart.submitCurrentPurchase();
	    verify(dao, times(1)).beginTransaction();
	    // No items, so no saves
	    verify(dao, never()).saveSoldItem(any(SoldItem.class));
	    verify(dao, times(1)).commitTransaction();
	    verify(dao, never()).rollbackTransaction();
	    // Should still be empty
	    assertTrue(cart.getAll().isEmpty());
	}

	// --- Constructor Tests ---
	@Test
	public void SubmitCurrentPurchaseWithOneItemTest() {
	    // Mocking for interaction verification
	    SalesSystemDAO dao = mock(SalesSystemDAO.class);
	    ShoppingCart cart = new ShoppingCart(dao);
	    SoldItem item = createSoldItem(1L, "Milk", 1.5, 2);
	    cart.addItem(item);
	    // Ensure cart is not empty
	    assertFalse(cart.getAll().isEmpty());
	    cart.submitCurrentPurchase();
	    verify(dao, times(1)).beginTransaction();
	    verify(dao, times(1)).saveSoldItem(item);
	    verify(dao, times(1)).commitTransaction();
	    verify(dao, never()).rollbackTransaction();
	    // Cart should be cleared
	    assertTrue(cart.getAll().isEmpty());
	}

	// --- Constructor Tests ---
	@Test
	public void SubmitCurrentPurchaseWithMultipleItemsTest() {
	    // Mocking for interaction verification
	    SalesSystemDAO dao = mock(SalesSystemDAO.class);
	    ShoppingCart cart = new ShoppingCart(dao);
	    SoldItem item1 = createSoldItem(1L, "Milk", 1.5, 2);
	    SoldItem item2 = createSoldItem(2L, "Bread", 2.0, 1);
	    cart.addItem(item1);
	    cart.addItem(item2);
	    // Ensure cart is not empty
	    assertFalse(cart.getAll().isEmpty());
	    cart.submitCurrentPurchase();
	    verify(dao, times(1)).beginTransaction();
	    verify(dao, times(1)).saveSoldItem(item1);
	    verify(dao, times(1)).saveSoldItem(item2);
	    verify(dao, times(1)).commitTransaction();
	    verify(dao, never()).rollbackTransaction();
	    // Cart should be cleared
	    assertTrue(cart.getAll().isEmpty());
	}

	// --- Constructor Tests ---
	@Test
	public void SubmitCurrentPurchaseThrowsExceptionOnSaveTest() {
	    // Mocking for interaction verification
	    SalesSystemDAO dao = mock(SalesSystemDAO.class);
	    ShoppingCart cart = new ShoppingCart(dao);
	    SoldItem item1 = createSoldItem(1L, "Milk", 1.5, 2);
	    SoldItem item2 = createSoldItem(2L, "Bread", 2.0, 1);
	    cart.addItem(item1);
	    cart.addItem(item2);
	    int initialCartSize = cart.getAll().size();
	    assertEquals(2, initialCartSize);
	    // Configure dao to throw an exception when saving item1
	    doThrow(new RuntimeException("Failed to save item1")).when(dao).saveSoldItem(item1);
	    try {
	        cart.submitCurrentPurchase();
	        fail("Expected RuntimeException to be thrown");
	    } catch (RuntimeException e) {
	        assertEquals("Failed to save item1", e.getMessage());
	    }
	    verify(dao, times(1)).beginTransaction();
	    // Called for item1, then exception
	    verify(dao, times(1)).saveSoldItem(item1);
	    // Item2 should not be saved as exception occurred on item1
	    verify(dao, never()).saveSoldItem(item2);
	    verify(dao, times(1)).rollbackTransaction();
	    verify(dao, never()).commitTransaction();
	    // Cart should NOT be cleared
	    assertEquals(initialCartSize, cart.getAll().size());
	    assertTrue(cart.getAll().contains(item1));
	    assertTrue(cart.getAll().contains(item2));
	}

	// --- Constructor Tests ---
	@Test
	public void SubmitCurrentPurchaseThrowsExceptionOnCommitTest() {
	    // Mocking for interaction verification
	    SalesSystemDAO dao = mock(SalesSystemDAO.class);
	    ShoppingCart cart = new ShoppingCart(dao);
	    SoldItem item1 = createSoldItem(1L, "Milk", 1.5, 2);
	    SoldItem item2 = createSoldItem(2L, "Bread", 2.0, 1);
	    cart.addItem(item1);
	    cart.addItem(item2);
	    int initialCartSize = cart.getAll().size();
	    assertEquals(2, initialCartSize);
	    // Configure dao to throw an exception when committing
	    doThrow(new RuntimeException("Failed to commit transaction")).when(dao).commitTransaction();
	    try {
	        cart.submitCurrentPurchase();
	        fail("Expected RuntimeException to be thrown");
	    } catch (RuntimeException e) {
	        assertEquals("Failed to commit transaction", e.getMessage());
	    }
	    verify(dao, times(1)).beginTransaction();
	    // All items are saved before commit attempt
	    verify(dao, times(1)).saveSoldItem(item1);
	    // All items are saved before commit attempt
	    verify(dao, times(1)).saveSoldItem(item2);
	    // Commit is called, then throws
	    verify(dao, times(1)).commitTransaction();
	    // Rollback should be called due to catch block
	    verify(dao, times(1)).rollbackTransaction();
	    // Cart should NOT be cleared
	    assertEquals(initialCartSize, cart.getAll().size());
	    assertTrue(cart.getAll().contains(item1));
	    assertTrue(cart.getAll().contains(item2));
	}

}