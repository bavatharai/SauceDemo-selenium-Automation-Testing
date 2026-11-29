package Pages;
import org.openqa.selenium.By;

import Base.basePage;

public class LoginPage extends basePage {
	
	
	By u = By.id("user-name");
	By p = By.id("password");
	By l = By.id("login-button");
	public void login(){
		driver.findElement(u).sendKeys("standard_user");
		driver.findElement(p).sendKeys("secret_sauce");
		driver.findElement(l).click();
	}
}