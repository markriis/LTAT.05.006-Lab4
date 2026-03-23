import ee.ut.math.tvt.salessystem.dataobjects.SoldItem;
import org.junit.Test;
import static org.junit.Assert.*;
import ee.ut.math.tvt.salessystem.dataobjects.StockItem;
import static org.mockito.Mockito.*;

public class SoldItemGTAI {


    // Delta for comparing double values due to potential precision issues
    private static final double DELTA = 0.0001;

    // --- Constructors Tests ---


	// --- Constructors Tests ---
	@Test
	public void SoldItemConstructorDefaultTest() {
	    SoldItem soldItem = new SoldItem();
	    assertNull("ID should be null by default", soldItem.getId());
	    assertNull("StockItem should be null by default", soldItem.getStockItem());
	    assertNull("Name should be null by default", soldItem.getName());
	    assertNull("Quantity should be null by default", soldItem.getQuantity());
	    assertEquals("Price should be 0.0 by default", 0.0, soldItem.getPrice(), DELTA);
	}

	// --- Constructors Tests ---
	@Test
	public void SoldItemConstructorWithStockItemAndQuantityValidTest() {
	    // Using a real StockItem for this test
	    StockItem stockItem = new StockItem(1L, "Laptop", "Powerful laptop", 1200.00, 10);
	    int quantity = 2;
	    SoldItem soldItem = new SoldItem(stockItem, quantity);
	    assertEquals("StockItem reference should be correctly set", stockItem, soldItem.getStockItem());
	    assertEquals("Name should be copied from StockItem", "Laptop", soldItem.getName());
	    assertEquals("Price should be copied from StockItem", 1200.00, soldItem.getPrice(), DELTA);
	    assertEquals("Quantity should be correctly set", Integer.valueOf(quantity), soldItem.getQuantity());
	    assertNull("ID should be null as it's not set by this constructor", soldItem.getId());
	}

	// --- Constructors Tests ---
	@Test
	public void SoldItemConstructorWithStockItemAndQuantityMockedStockItemTest() {
	    // Using a mocked StockItem to ensure specific behavior
	    StockItem mockStockItem = mock(StockItem.class);
	    when(mockStockItem.getName()).thenReturn("Mocked Item");
	    when(mockStockItem.getPrice()).thenReturn(50.00);
	    int quantity = 3;
	    SoldItem soldItem = new SoldItem(mockStockItem, quantity);
	    assertEquals("StockItem reference should be correctly set", mockStockItem, soldItem.getStockItem());
	    assertEquals("Name should be copied from mocked StockItem", "Mocked Item", soldItem.getName());
	    assertEquals("Price should be copied from mocked StockItem", 50.00, soldItem.getPrice(), DELTA);
	    assertEquals("Quantity should be correctly set", Integer.valueOf(quantity), soldItem.getQuantity());
	    assertNull("ID should be null as it's not set by this constructor", soldItem.getId());
	    // Verify that getName() and getPrice() were called on the mock
	    verify(mockStockItem, times(1)).getName();
	    verify(mockStockItem, times(1)).getPrice();
	}

	// --- Constructors Tests ---
	@Test
	public void GetIdSetIdValidTest() {
	    SoldItem soldItem = new SoldItem();
	    Long expectedId = 12345L;
	    soldItem.setId(expectedId);
	    assertEquals("ID should be correctly set and retrieved", expectedId, soldItem.getId());
	}

	// --- Constructors Tests ---
	@Test
	public void GetIdSetIdNullTest() {
	    SoldItem soldItem = new SoldItem();
	    soldItem.setId(null);
	    assertNull("ID should be null when set to null", soldItem.getId());
	}

	// --- Constructors Tests ---
	@Test
	public void GetNameSetNameValidTest() {
	    SoldItem soldItem = new SoldItem();
	    String expectedName = "New Product Name";
	    soldItem.setName(expectedName);
	    assertEquals("Name should be correctly set and retrieved", expectedName, soldItem.getName());
	}

	// --- Constructors Tests ---
	@Test
	public void GetNameSetNameNullTest() {
	    SoldItem soldItem = new SoldItem();
	    soldItem.setName(null);
	    assertNull("Name should be null when set to null", soldItem.getName());
	}

	// --- Constructors Tests ---
	@Test
	public void GetPriceSetPriceValidTest() {
	    SoldItem soldItem = new SoldItem();
	    double expectedPrice = 75.25;
	    soldItem.setPrice(expectedPrice);
	    assertEquals("Price should be correctly set and retrieved", expectedPrice, soldItem.getPrice(), DELTA);
	}

	// --- Constructors Tests ---
	@Test
	public void GetPriceSetPriceZeroTest() {
	    SoldItem soldItem = new SoldItem();
	    soldItem.setPrice(0.0);
	    assertEquals("Price should be 0.0 when set to 0.0", 0.0, soldItem.getPrice(), DELTA);
	}

	// --- Constructors Tests ---
	@Test
	public void GetPriceSetPriceNegativeTest() {
	    SoldItem soldItem = new SoldItem();
	    // Negative price, though usually invalid in business logic, should be settable by the POJO
	    double expectedPrice = -10.0;
	    soldItem.setPrice(expectedPrice);
	    assertEquals("Price should be settable to a negative value", expectedPrice, soldItem.getPrice(), DELTA);
	}

	// --- Constructors Tests ---
	@Test
	public void GetQuantitySetQuantityValidTest() {
	    SoldItem soldItem = new SoldItem();
	    Integer expectedQuantity = 7;
	    soldItem.setQuantity(expectedQuantity);
	    assertEquals("Quantity should be correctly set and retrieved", expectedQuantity, soldItem.getQuantity());
	}

	// --- Constructors Tests ---
	@Test
	public void GetQuantitySetQuantityZeroTest() {
	    SoldItem soldItem = new SoldItem();
	    soldItem.setQuantity(0);
	    assertEquals("Quantity should be 0 when set to 0", Integer.valueOf(0), soldItem.getQuantity());
	}

	// --- Constructors Tests ---
	@Test
	public void GetQuantitySetQuantityNegativeTest() {
	    SoldItem soldItem = new SoldItem();
	    // Negative quantity, though usually invalid, should be settable by the POJO
	    Integer expectedQuantity = -1;
	    soldItem.setQuantity(expectedQuantity);
	    assertEquals("Quantity should be settable to a negative value", expectedQuantity, soldItem.getQuantity());
	}

	// --- Constructors Tests ---
	@Test
	public void GetQuantitySetQuantityNullTest() {
	    SoldItem soldItem = new SoldItem();
	    soldItem.setQuantity(null);
	    assertNull("Quantity should be null when set to null", soldItem.getQuantity());
	}

	// --- Constructors Tests ---
	@Test
	public void GetStockItemSetStockItemValidTest() {
	    SoldItem soldItem = new SoldItem();
	    StockItem expectedStockItem = new StockItem(2L, "Keyboard", "Mechanical keyboard", 80.0, 20);
	    soldItem.setStockItem(expectedStockItem);
	    assertEquals("StockItem should be correctly set and retrieved", expectedStockItem, soldItem.getStockItem());
	}

	// --- Constructors Tests ---
	@Test
	public void GetStockItemSetStockItemNullTest() {
	    SoldItem soldItem = new SoldItem();
	    soldItem.setStockItem(null);
	    assertNull("StockItem should be null when set to null", soldItem.getStockItem());
	}

	// --- Constructors Tests ---
	@Test
	public void GetSumPositiveValuesTest() {
	    SoldItem soldItem = new SoldItem();
	    soldItem.setPrice(15.00);
	    soldItem.setQuantity(3);
	    assertEquals("Sum should be price * quantity for positive values", 45.00, soldItem.getSum(), DELTA);
	}

	// --- Constructors Tests ---
	@Test
	public void GetSumZeroQuantityTest() {
	    SoldItem soldItem = new SoldItem();
	    soldItem.setPrice(25.00);
	    soldItem.setQuantity(0);
	    assertEquals("Sum should be 0.0 when quantity is 0", 0.0, soldItem.getSum(), DELTA);
	}

	// --- Constructors Tests ---
	@Test
	public void GetSumZeroPriceTest() {
	    SoldItem soldItem = new SoldItem();
	    soldItem.setPrice(0.0);
	    soldItem.setQuantity(5);
	    assertEquals("Sum should be 0.0 when price is 0.0", 0.0, soldItem.getSum(), DELTA);
	}

	// --- Constructors Tests ---
	@Test
	public void GetSumNegativePriceTest() {
	    SoldItem soldItem = new SoldItem();
	    soldItem.setPrice(-10.0);
	    soldItem.setQuantity(2);
	    assertEquals("Sum should be calculated correctly with a negative price", -20.0, soldItem.getSum(), DELTA);
	}

	// --- Constructors Tests ---
	@Test
	public void GetSumNegativeQuantityTest() {
	    SoldItem soldItem = new SoldItem();
	    soldItem.setPrice(5.0);
	    soldItem.setQuantity(-4);
	    assertEquals("Sum should be calculated correctly with a negative quantity", -20.0, soldItem.getSum(), DELTA);
	}

	// --- Constructors Tests ---
	@Test(expected = NullPointerException.class)
	public void GetSumNullQuantityTest() {
	    SoldItem soldItem = new SoldItem();
	    soldItem.setPrice(10.0);
	    soldItem.setQuantity(null);
	    // This line is expected to throw NullPointerException
	    soldItem.getSum();
	}

	// --- Constructors Tests ---
	@Test
	public void ToStringValidFieldsTest() {
	    SoldItem soldItem = new SoldItem();
	    soldItem.setId(99L);
	    soldItem.setName("Webcam");
	    String expected = "SoldItem{id=99, name='Webcam'}";
	    assertEquals("toString should format correctly with valid ID and Name", expected, soldItem.toString());
	}

	// --- Constructors Tests ---
	@Test
	public void ToStringNullIdAndNameTest() {
	    SoldItem soldItem = new SoldItem();
	    // ID and Name are null by default with the default constructor
	    // String.format handles null objects as "null" string
	    String expected = "SoldItem{id=null, name='null'}";
	    assertEquals("toString should format correctly with null ID and Name", expected, soldItem.toString());
	}

}