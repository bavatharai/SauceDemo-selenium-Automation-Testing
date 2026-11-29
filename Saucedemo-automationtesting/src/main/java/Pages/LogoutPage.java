package Pages;

import org.openqa.selenium.By;
import Base.basePage;

public class LogoutPage extends basePage {
    
    By burgerMenu = By.id("react-burger-menu-btn");
    By logoutBtn = By.id("logout_sidebar_link");
    By backHome = By.id("back-to-products");
    
    public void goBackHome() {
        driver.findElement(backHome).click();
    }
    
    public void logout() throws InterruptedException {
        driver.findElement(burgerMenu).click();
        Thread.sleep(1500);
        driver.findElement(logoutBtn).click();
        Thread.sleep(1000);
    }
}