package Vineeth;

import org.testng.annotations.Test;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import PageObjects.CartPage;
import PageObjects.CheckoutPage;
import PageObjects.LandingPage;
import PageObjects.ProductCatalouge;
import TestComponents.BaseTest;
import TestComponents.Retry;
import io.github.bonigarcia.wdm.WebDriverManager;

public class ErrorValidation extends BaseTest{


	@Test(groups= {"ErrorHandle"},retryAnalyzer=Retry.class)
		
	public void submitOrder() throws IOException
	{
			
		String ProductName = "ZARA COAT 3";
		String userEMail= "vineethvatadi@gmail.com";
		String Password = "Satya@123";
		String countryName = "india";

		land.LoginApplication(userEMail, Password);
		
	}

		
		//Convert tests to testng so testng xml file is populated
		
		@Test
		public void submitOrderVal() throws IOException
		{
				
			String ProductName = "ZARA COAT 3";
			String userEMail= "vineethvatadi@gmail.com";
			String Password = "Satya@123";
			String countryName = "india";
			land.LoginApplication(userEMail, Password);
			ProductCatalouge productcat = new ProductCatalouge(driver);
			List<WebElement> products = productcat.getProductList();
			productcat.addProductToCart(ProductName);	
		productcat.goToCartPage();	
		CartPage cart = new CartPage(driver);
		Boolean match = cart.verifyCartDisplay(ProductName);
		Assert.assertTrue(match);

			
		}
}