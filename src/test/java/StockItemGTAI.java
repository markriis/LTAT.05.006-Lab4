import org.junit.Test;
import static org.junit.Assert.*;
import ee.ut.math.tvt.salessystem.dataobjects.StockItem;

public class StockItemGTAI {


    // Test for the default constructor to ensure fields are initialized to default values (null/0)


	// Test for the default constructor to ensure fields are initialized to default values (null/0)
	@Test
	public void StockItemDefaultConstructorInitializationTest() {
	    StockItem item = new StockItem();
	    assertNull("ID should be null after default construction", item.getId());
	    assertNull("Name should be null after default construction", item.getName());
	    // Use delta for double comparison
	    assertEquals("Price should be 0.0 after default construction", 0.0, item.getPrice(), 0.001);
	    assertNull("Description should be null after default construction", item.getDescription());
	    assertEquals("Quantity should be 0 after default construction", 0, item.getQuantity());
	}

	// Test for the default constructor to ensure fields are initialized to default values (null/0)
	@Test
	public void StockItemParameterizedConstructorInitializationTest() {
	    Long id = 1L;
	    String name = "Test Item";
	    String description = "A test item description";
	    double price = 10.50;
	    int quantity = 5;
	    StockItem item = new StockItem(id, name, description, price, quantity);
	    assertEquals("ID should match constructor argument", id, item.getId());
	    assertEquals("Name should match constructor argument", name, item.getName());
	    assertEquals("Description should match constructor argument", description, item.getDescription());
	    assertEquals("Price should match constructor argument", price, item.getPrice(), 0.001);
	    assertEquals("Quantity should match constructor argument", quantity, item.getQuantity());
	}

	// Test for the default constructor to ensure fields are initialized to default values (null/0)
	@Test
	public void getIdAfterSetIdWithValueTest() {
	    StockItem item = new StockItem();
	    Long expectedId = 100L;
	    item.setId(expectedId);
	    assertEquals("getId should return the set ID", expectedId, item.getId());
	}

	// Test for the default constructor to ensure fields are initialized to default values (null/0)
	@Test
	public void getIdAfterSetIdWithNullTest() {
	    StockItem item = new StockItem(1L, "Initial", "Initial", 1.0, 1);
	    item.setId(null);
	    assertNull("getId should return null when null is set for ID", item.getId());
	}

	// Test for the default constructor to ensure fields are initialized to default values (null/0)
	@Test
	public void setIdUpdatesValueTest() {
	    StockItem item = new StockItem(1L, "Old Name", "Old Desc", 1.0, 1);
	    Long newId = 2L;
	    item.setId(newId);
	    assertEquals("setId should change the ID to the new value", newId, item.getId());
	}

	// Test for the default constructor to ensure fields are initialized to default values (null/0)
	@Test
	public void getNameAfterSetWithNameTest() {
	    StockItem item = new StockItem();
	    String expectedName = "New Name";
	    item.setName(expectedName);
	    assertEquals("getName should return the set name", expectedName, item.getName());
	}

	// Test for the default constructor to ensure fields are initialized to default values (null/0)
	@Test
	public void getNameAfterSetWithNullNameTest() {
	    StockItem item = new StockItem(1L, "Initial", "Initial", 1.0, 1);
	    item.setName(null);
	    assertNull("getName should return null when null is set for name", item.getName());
	}

	// Test for the default constructor to ensure fields are initialized to default values (null/0)
	@Test
	public void getNameAfterSetWithEmptyNameTest() {
	    StockItem item = new StockItem();
	    String expectedName = "";
	    item.setName(expectedName);
	    assertEquals("getName should return an empty string when empty string is set for name", expectedName, item.getName());
	}

	// Test for the default constructor to ensure fields are initialized to default values (null/0)
	@Test
	public void setNameUpdatesValueTest() {
	    StockItem item = new StockItem(1L, "Old Name", "Old Desc", 1.0, 1);
	    String newName = "Updated Name";
	    item.setName(newName);
	    assertEquals("setName should change the name to the new value", newName, item.getName());
	}

	// Test for the default constructor to ensure fields are initialized to default values (null/0)
	@Test
	public void getDescriptionAfterSetDescriptionTest() {
	    StockItem item = new StockItem();
	    String expectedDescription = "A detailed description for the item";
	    item.setDescription(expectedDescription);
	    assertEquals("getDescription should return the set description", expectedDescription, item.getDescription());
	}

	// Test for the default constructor to ensure fields are initialized to default values (null/0)
	@Test
	public void getDescriptionAfterSetDescriptionWithNullTest() {
	    StockItem item = new StockItem(1L, "Item", "Initial Desc", 1.0, 1);
	    item.setDescription(null);
	    assertNull("getDescription should return null when null is set for description", item.getDescription());
	}

	// Test for the default constructor to ensure fields are initialized to default values (null/0)
	@Test
	public void getDescriptionAfterSetDescriptionWithEmptyTest() {
	    StockItem item = new StockItem();
	    String expectedDescription = "";
	    item.setDescription(expectedDescription);
	    assertEquals("getDescription should return an empty string when empty string is set for description", expectedDescription, item.getDescription());
	}

	// Test for the default constructor to ensure fields are initialized to default values (null/0)
	@Test
	public void setDescriptionUpdatesValueTest() {
	    StockItem item = new StockItem(1L, "Item", "Old Description", 1.0, 1);
	    String newDescription = "New Description Updated";
	    item.setDescription(newDescription);
	    assertEquals("setDescription should change the description to the new value", newDescription, item.getDescription());
	}

	// Test for the default constructor to ensure fields are initialized to default values (null/0)
	@Test
	public void getPriceAfterSetPricePositiveTest() {
	    StockItem item = new StockItem();
	    double expectedPrice = 99.99;
	    item.setPrice(expectedPrice);
	    assertEquals("getPrice should return the set positive price", expectedPrice, item.getPrice(), 0.001);
	}

	// Test for the default constructor to ensure fields are initialized to default values (null/0)
	@Test
	public void getPriceAfterSetPriceZeroTest() {
	    StockItem item = new StockItem();
	    double expectedPrice = 0.0;
	    item.setPrice(expectedPrice);
	    assertEquals("getPrice should return 0.0 when 0.0 is set", expectedPrice, item.getPrice(), 0.001);
	}

	// Test for the default constructor to ensure fields are initialized to default values (null/0)
	@Test
	public void getPriceAfterSetPriceNegativeTest() {
	    StockItem item = new StockItem();
	    double expectedPrice = -5.50;
	    item.setPrice(expectedPrice);
	    assertEquals("getPrice should return the set negative price", expectedPrice, item.getPrice(), 0.001);
	}

	// Test for the default constructor to ensure fields are initialized to default values (null/0)
	@Test
	public void setPriceUpdatesValueTest() {
	    StockItem item = new StockItem(1L, "Item", "Desc", 10.0, 1);
	    double newPrice = 20.0;
	    item.setPrice(newPrice);
	    assertEquals("setPrice should change the price to the new value", newPrice, item.getPrice(), 0.001);
	}

	// Test for the default constructor to ensure fields are initialized to default values (null/0)
	@Test
	public void getQuantityAfterSetQuantityPositiveTest() {
	    StockItem item = new StockItem();
	    int expectedQuantity = 15;
	    item.setQuantity(expectedQuantity);
	    assertEquals("getQuantity should return the set positive quantity", expectedQuantity, item.getQuantity());
	}

	// Test for the default constructor to ensure fields are initialized to default values (null/0)
	@Test
	public void getQuantityAfterSetQuantityZeroTest() {
	    StockItem item = new StockItem();
	    int expectedQuantity = 0;
	    item.setQuantity(expectedQuantity);
	    assertEquals("getQuantity should return 0 when 0 is set", expectedQuantity, item.getQuantity());
	}

	// Test for the default constructor to ensure fields are initialized to default values (null/0)
	@Test
	public void getQuantityAfterSetQuantityNegativeTest() {
	    StockItem item = new StockItem();
	    int expectedQuantity = -3;
	    item.setQuantity(expectedQuantity);
	    assertEquals("getQuantity should return the set negative quantity", expectedQuantity, item.getQuantity());
	}

	// Test for the default constructor to ensure fields are initialized to default values (null/0)
	@Test
	public void setQuantityUpdatesValueTest() {
	    StockItem item = new StockItem(1L, "Item", "Desc", 1.0, 10);
	    int newQuantity = 20;
	    item.setQuantity(newQuantity);
	    assertEquals("setQuantity should change the quantity to the new value", newQuantity, item.getQuantity());
	}

	// Test for the default constructor to ensure fields are initialized to default values (null/0)
	@Test
	public void toStringFormatsCorrectlyTest() {
	    Long id = 123L;
	    String name = "Laptop";
	    // Ensure id is not null for String.format("%d", id)
	    StockItem item = new StockItem(id, name, "Powerful laptop", 1200.00, 10);
	    String expectedString = String.format("StockItem{id=%d, name='%s'}", id, name);
	    assertEquals("toString should format the output correctly", expectedString, item.toString());
	}

}