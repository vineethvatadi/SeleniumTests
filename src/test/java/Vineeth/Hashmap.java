package Vineeth;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.AssertJUnit;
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
import java.util.HashMap;

import PageObjects.CartPage;
import PageObjects.CheckoutPage;
import PageObjects.LandingPage;
import PageObjects.ProductCatalouge;
import TestComponents.BaseTest;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Hashmap extends BaseTest{



		@Test(dataProvider="dataSet", groups= {"Purchase"})
	public void submitOrder(HashMap<String,String> input) throws IOException
	{
			
		//String ProductName = "ZARA COAT 3";
		//String userEMail= "vineethvatadi@gmail.com";
		//String Password = "Satya@123";
		String countryName = "india";

		land.LoginApplication(input.get("email"), input.get("password"));
		
		//ProductCatalouge POM
		ProductCatalouge productcat = new ProductCatalouge(driver);
		List<WebElement> products = productcat.getProductList();
		productcat.addProductToCart(input.get("product"));
		
		/* for(WebElement product: products)
		{
			String productName = product.findElement(By.cssSelector("b")).getText();
			
			if(productName.contains(ProductName))
			{
				System.out.println("Product name is :"+ productName);
				driver.findElement(By.cssSelector(".card-body button:last-of-type")).click();
				break;
			}
		} */
		
		
	productcat.goToCartPage();
		
		
	CartPage cart = new CartPage(driver);
	Boolean match = cart.verifyCartDisplay(input.get("product"));
	Assert.assertTrue(match);
	cart.goToCheckoutPage();
	
	
	CheckoutPage checkout = new CheckoutPage(driver);
	checkout.enterDetails(countryName);
	checkout.submitButton();
	String msg =checkout.verifyConfirmMsg();
	AssertJUnit.assertTrue(msg.equalsIgnoreCase("Thankyou for the order."));
	//Assert.assertEquals(msg, " Thankyou for the order. ");	
		
	}
		
		
		//here first submitorder will run and then orderverifydetails test will run. DEPENDECY Test cases
		
	/*	@Test(dependsOnMethods= {"submitOrder"})
		
		public void OrderVerifyDetails() 
		{
			//Verify the order detail validation in the page
		} */
			
		
		
		
		@DataProvider
		public Object[][] dataSet()
		{
			HashMap<String,String> map = new HashMap<String,String>();
			map.put("email", "vineethvatadi@gmail.com");
			map.put("password", "Satya@123");
			map.put("product", "ZARA COAT 3");
			
			  HashMap<String, String> map2 = new HashMap<>();
			    map2.put("email", "vineethvatadi@gmail.com");
			    map2.put("password", "Satya@123");
			    map2.put("product", "ADIDAS ORIGINAL");
			
			    return new Object[][] { { map}, { map2 } };
		}
		
}

//Testng xml: Groups this will run the methods that we mention 
//Always==run irrespective of other annotations mentioned
//run the test cases in parallel then mention that in the <Suite> level.
//mention the multiple test cases in the individual <test> level.


//Dataprovider - which will give diff data sets to run the tests
//Added groups for that so we can run the file with specific mentioned group(especially for the smoke or sanity tests)
//HashMap<Object,Object> ,because Object can be any data type if we mention as Object












