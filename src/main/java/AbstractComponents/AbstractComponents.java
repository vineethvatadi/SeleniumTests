package AbstractComponents;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AbstractComponents {
	
	WebDriver driver;
	WebDriverWait wait;
	
	public AbstractComponents(WebDriver driver)
	{
		this.driver = driver;
		this.wait = new WebDriverWait(driver,5);
	}
	
	//@FindBy(css="button[routerlink*='cart']")
	//WebElement cartele;
	
	public void waitForElementToAppear(By FindBy)
	{
		//WebDriverWait wait = new WebDriverWait(driver,5);
		wait.until(ExpectedConditions.visibilityOfElementLocated(FindBy));
	}
	
	public void invisibilityOf(WebElement ele)
	{
		//WebDriverWait wait = new WebDriverWait(driver,5);
		wait.until(ExpectedConditions.invisibilityOf(ele));
	}
	
	public void invisibilityOfElementLocated(By FindBy)
	{
		//WebDriverWait wait = new WebDriverWait(driver,5);
		wait.until(ExpectedConditions.invisibilityOfElementLocated(FindBy));
	}
	
	
	public void goToCartPage()
	{
		WebElement cartbutton = driver.findElement(By.cssSelector("button[routerlink*='cart']"));
		cartbutton.click();
	}
	
	
	

}
