package saucedemomain;

import org.testng.annotations.AfterMethod;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import Base.basePage;           
import Pages.LoginPage;
import Pages.ProductPage;
import Pages.CartPage;
import Pages.CheckoutPage;
import Pages.LogoutPage;

public class saucedemomain extends basePage {

	@BeforeMethod
	public void setUp() {
		
		initDriver();
	}
	
	@Test(priority = 1)
	public void fullOrderTest() throws InterruptedException {
		LoginPage login = new LoginPage();
		login.login();
		Thread.sleep(2000);
		
		ProductPage prod = new ProductPage();
		prod.addProduct();
		Thread.sleep(2000);
		
		CartPage cart = new CartPage();
		cart.goCheckout();
		Thread.sleep(2000);
		
		CheckoutPage check=new CheckoutPage();
		check.finishOrder();
		Thread.sleep(2000);

		LogoutPage logoutPage = new LogoutPage();
		logoutPage.goBackHome();
		logoutPage.logout();
		
		
	}
	
	@AfterMethod
	public void tearDown() {
		quitDriver();
	}
}