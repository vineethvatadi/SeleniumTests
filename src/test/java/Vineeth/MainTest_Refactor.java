package Vineeth;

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

import PageObjects.CartPage;
import PageObjects.LandingPage;
import PageObjects.LandingPage_Refactor;
import PageObjects.ProductCatalouge;
import PageObjects.ProductCatalouge_Refactor;
import io.github.bonigarcia.wdm.WebDriverManager;

public class MainTest_Refactor {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		
		String ProductName = "ZARA COAT 3";
		String userEMail= "vineethvatadi@gmail.com";
		String Password = "Satya@123";
		
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.manage().window().maximize();
		
		//LandingPage POM
		LandingPage_Refactor land1 = new LandingPage_Refactor(driver);
		land1.goTo();
		ProductCatalouge_Refactor productcat1 =land1.LoginApplication(userEMail, Password);
		
		//ProductCatalouge POM
		
		List<WebElement> products = productcat1.getProductList();
		productcat1.addProductToCart(ProductName);
		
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
		
		
	productcat1.goToCartPage();
		
		
	CartPage cart = new CartPage(driver);
	Boolean match = cart.verifyCartDisplay(ProductName);
	Assert.assertTrue(match);
	cart.goToCheckoutPage();

	
	Actions a = new Actions(driver);
	a.sendKeys(driver.findElement(By.cssSelector("[placeholder='Select Country']")), "india").build().perform();
	
	driver.findElement(By.cssSelector(".ta-item:nth-of-type(2)")).click();
	
	driver.findElement(By.cssSelector(".action__submit")).click();
	
	String msg = driver.findElement(By.cssSelector(".hero-primary")).getText();
	//Assert.assertTrue(msg.equalsIgnoreCase("Thankyou for the order."));
	//Assert.assertEquals(msg, " Thankyou for the order. ");	
	driver.close();
		
	}
}