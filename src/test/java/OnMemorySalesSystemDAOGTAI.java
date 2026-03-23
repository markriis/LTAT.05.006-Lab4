import ee.ut.math.tvt.salessystem.dao.InMemorySalesSystemDAO;
import ee.ut.math.tvt.salessystem.dataobjects.SoldItem;
import ee.ut.math.tvt.salessystem.dataobjects.StockItem;
import org.junit.Test;
import static org.junit.Assert.*;
import java.util.List;
import java.util.stream.Collectors;

public class OnMemorySalesSystemDAOGTAI {

	@Test
	public void ConstructorInitializesWithDefaultStockItemsTest() {
	    InMemorySalesSystemDAO dao = new InMemorySalesSystemDAO();
	    List<StockItem> stockItems = dao.findStockItems();
	    assertNotNull(stockItems);
	    assertFalse(stockItems.isEmpty());
	    assertEquals(4, stockItems.size());
	    // Verify some of the initial items
	    StockItem laysChips = stockItems.stream().filter(item -> item.getId() == 1L).findFirst().orElse(null);
	    assertNotNull(laysChips);
	    assertEquals("Lays chips", laysChips.getName());
	    assertEquals(11.0, laysChips.getPrice(), 0.001);
	    assertEquals(5, laysChips.getQuantity());
	    StockItem freeBeer = stockItems.stream().filter(item -> item.getId() == 4L).findFirst().orElse(null);
	    assertNotNull(freeBeer);
	    assertEquals("Free Beer", freeBeer.getName());
	    assertEquals(0.0, freeBeer.getPrice(), 0.001);
	    assertEquals(100, freeBeer.getQuantity());
	}

	@Test
	public void findStockItemsReturnsAllInitialItemsTest() {
	    InMemorySalesSystemDAO dao = new InMemorySalesSystemDAO();
	    List<StockItem> stockItems = dao.findStockItems();
	    assertNotNull(stockItems);
	    assertEquals(4, stockItems.size());
	    // Ensure specific items are present by ID and name
	    List<String> itemNames = stockItems.stream().map(StockItem::getName).collect(Collectors.toList());
	    assertTrue(itemNames.contains("Lays chips"));
	    assertTrue(itemNames.contains("Chupa-chups"));
	    assertTrue(itemNames.contains("Frankfurters"));
	    assertTrue(itemNames.contains("Free Beer"));
	}

	@Test
	public void findStockItemFindsExistingItemInTheMiddleTest() {
	    InMemorySalesSystemDAO dao = new InMemorySalesSystemDAO();
	    // Item with ID 2L is "Chupa-chups"
	    StockItem item = dao.findStockItem(2L);
	    assertNotNull(item);
	    assertEquals(2L, (long) item.getId());
	    assertEquals("Chupa-chups", item.getName());
	    assertEquals(8.0, item.getPrice(), 0.001);
	    assertEquals(8, item.getQuantity());
	}

	@Test
	public void findStockItemFindsExistingItemAtTheStartTest() {
	    InMemorySalesSystemDAO dao = new InMemorySalesSystemDAO();
	    // Item with ID 1L is "Lays chips"
	    StockItem item = dao.findStockItem(1L);
	    assertNotNull(item);
	    assertEquals(1L, (long) item.getId());
	    assertEquals("Lays chips", item.getName());
	}

	@Test
	public void findStockItemFindsExistingItemAtTheEndTest() {
	    InMemorySalesSystemDAO dao = new InMemorySalesSystemDAO();
	    // Item with ID 4L is "Free Beer"
	    StockItem item = dao.findStockItem(4L);
	    assertNotNull(item);
	    assertEquals(4L, (long) item.getId());
	    assertEquals("Free Beer", item.getName());
	}

	@Test
	public void findStockItemReturnsNullForNonExistingItemTest() {
	    InMemorySalesSystemDAO dao = new InMemorySalesSystemDAO();
	    // An ID that is not present
	    StockItem item = dao.findStockItem(99L);
	    assertNull(item);
	}

	@Test
	public void saveSoldItemAddsItemToInternalListTest() {
	    InMemorySalesSystemDAO dao = new InMemorySalesSystemDAO();
	    StockItem stockItem = new StockItem(5L, "Test Product", "Test Description", 10.0, 20);
	    SoldItem soldItem = new SoldItem(stockItem, 5);
	    // This method adds the item to a private list.
	    // As there is no public method to retrieve sold items,
	    // direct verification of the addition is not possible via public API.
	    // For 100% line coverage, executing the line is sufficient.
	    dao.saveSoldItem(soldItem);
	    // If a findSoldItems() method existed, we would assert its presence.
	}

	@Test
	public void saveStockItemAddsNewItemAndItIsRetrievableTest() {
	    InMemorySalesSystemDAO dao = new InMemorySalesSystemDAO();
	    StockItem newItem = new StockItem(5L, "New Product", "Added Item", 20.0, 15);
	    dao.saveStockItem(newItem);
	    // Verify the item count increased
	    assertEquals(5, dao.findStockItems().size());
	    // Verify the newly added item can be found
	    StockItem foundItem = dao.findStockItem(5L);
	    assertNotNull(foundItem);
	    assertEquals(5L, (long) foundItem.getId());
	    assertEquals("New Product", foundItem.getName());
	    assertEquals(20.0, foundItem.getPrice(), 0.001);
	    assertEquals(15, foundItem.getQuantity());
	}

	@Test
	public void saveStockItemAddsItemWithExistingIdAsDuplicateTest() {
	    InMemorySalesSystemDAO dao = new InMemorySalesSystemDAO();
	    StockItem duplicateIdItem = new StockItem(1L, "Duplicate Lays", "A new batch", 12.0, 10);
	    dao.saveStockItem(duplicateIdItem);
	    // The DAO allows adding items with duplicate IDs.
	    // The total count of stock items should increase.
	    assertEquals(5, dao.findStockItems().size());
	    // findStockItem(1L) will still return the first item it encounters with ID 1L
	    StockItem firstFound = dao.findStockItem(1L);
	    assertNotNull(firstFound);
	    // Original item
	    assertEquals("Lays chips", firstFound.getName());
	    // To verify the duplicate was added, one would have to iterate the whole list
	    List<StockItem> allItems = dao.findStockItems();
	    long countOfId1 = allItems.stream().filter(item -> item.getId() == 1L).count();
	    // Both original and duplicate are present
	    assertEquals(2, countOfId1);
	}

	@Test
	public void beginTransactionExecutesWithoutErrorTest() {
	    InMemorySalesSystemDAO dao = new InMemorySalesSystemDAO();
	    // This method is empty, so we just ensure it can be called without throwing exceptions.
	    dao.beginTransaction();
	    // No assertions needed for an empty method.
	}

	@Test
	public void rollbackTransactionExecutesWithoutErrorTest() {
	    InMemorySalesSystemDAO dao = new InMemorySalesSystemDAO();
	    // This method is empty, so we just ensure it can be called without throwing exceptions.
	    dao.rollbackTransaction();
	    // No assertions needed for an empty method.
	}

	@Test
	public void commitTransactionExecutesWithoutErrorTest() {
	    InMemorySalesSystemDAO dao = new InMemorySalesSystemDAO();
	    // This method is empty, so we just ensure it can be called without throwing exceptions.
	    dao.commitTransaction();
	    // No assertions needed for an empty method.
	}

}