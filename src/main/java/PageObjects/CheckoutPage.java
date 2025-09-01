package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import AbstractComponents.AbstractComponents;

public class CheckoutPage extends AbstractComponents {
	
WebDriver driver;
	
	public CheckoutPage(WebDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	//a.sendKeys(driver.findElement(By.cssSelector("[placeholder='Select Country']")), "india").build().perform();
	@FindBy(css="[placeholder='Select Country']")
	WebElement entercountryname;
	
	//driver.findElement(By.cssSelector(".ta-item:nth-of-type(2)")).click();
	@FindBy(css=".ta-item:nth-of-type(2)")
	WebElement selectcountry;
	
	//driver.findElement(By.cssSelector(".action__submit")).click();
	@FindBy(css=".action__submit")
	WebElement submitbtn;
	
	//driver.findElement(By.cssSelector(".hero-primary"))
	@FindBy(css=".hero-primary")
	WebElement confirmmsg;
	
	public void enterDetails(String countryName)
	{
		Actions a = new Actions(driver);
		a.sendKeys(entercountryname, countryName).build().perform();
		selectcountry.click();
		
	}
	
	
	public void submitButton()
	{
		submitbtn.click();
		
	}
	
	public String verifyConfirmMsg()
	{
		String msg = confirmmsg.getText();
		return msg;
	}
	
	
	

}
