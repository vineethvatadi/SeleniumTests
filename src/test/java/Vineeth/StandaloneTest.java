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

import io.github.bonigarcia.wdm.WebDriverManager;

public class StandaloneTest {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		
		String ProductName = "ZARA COAT 3";
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/client");
		driver.findElement(By.id("userEmail")).sendKeys("vineethvatadi@gmail.com");
		driver.findElement(By.cssSelector("input[id='userPassword']")).sendKeys("Satya@123");
		driver.findElement(By.cssSelector("input[type='submit']")).click();
		
		WebDriverWait wait = new WebDriverWait(driver,5);
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));
		
		List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));
		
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
		
		WebElement prod = products.stream().filter(product->
		product.findElement(By.cssSelector("b")).getText().equals(ProductName)).findFirst().orElse(null);
		prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();
		
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
		
		wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
		
		wait.until(ExpectedConditions.invisibilityOfElementLocated(
			    By.cssSelector(".ngx-spinner-overlay")));
		
		
		WebElement cartbutton = driver.findElement(By.cssSelector("button[routerlink*='cart']"));
		cartbutton.click();
		
		
	List<WebElement> items = driver.findElements(By.cssSelector(".cartSection h3"));
	
	Boolean match = items.stream().anyMatch(item-> item.getText().equals(ProductName));
	//Assert.assertTrue(match);
	
	
	driver.findElement(By.cssSelector(".totalRow button")).click();
	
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