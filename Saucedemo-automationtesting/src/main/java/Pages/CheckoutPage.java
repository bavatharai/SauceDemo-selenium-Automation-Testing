package Pages;
import org.openqa.selenium.By;
import Base.basePage;

public class CheckoutPage extends basePage {
	By firstname = By.id("first-name");
	By lastname = By.id("last-name");
	By zipcode = By.id("postal-code");
	By contin = By.id("continue");
	By finish = By.id("finish");
	
	public void finishOrder() {
		driver.findElement(firstname).sendKeys("Bavatharni");
		driver.findElement(lastname).sendKeys("Sathiyamoorthi");
		driver.findElement(zipcode).sendKeys("622001");
		driver.findElement(contin).click();
		driver.findElement(finish).click();
	}
}