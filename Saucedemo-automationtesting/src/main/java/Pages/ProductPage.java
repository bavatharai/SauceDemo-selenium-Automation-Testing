package Pages;
import org.openqa.selenium.By;
import Base.basePage;

public class ProductPage extends basePage {
	By add = By.id("add-to-cart-sauce-labs-backpack");
	By cart = By.className("shopping_cart_link");
	
	public void addProduct() {
		driver.findElement(add).click();
		driver.findElement(cart).click();
	}
}