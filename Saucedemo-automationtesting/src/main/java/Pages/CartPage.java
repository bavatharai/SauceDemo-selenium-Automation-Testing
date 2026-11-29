package Pages;
import org.openqa.selenium.By;
import Base.basePage;

public class CartPage extends basePage {
	By checkout = By.id("checkout");
	
	public void goCheckout() {
		driver.findElement(checkout).click();
	}
}