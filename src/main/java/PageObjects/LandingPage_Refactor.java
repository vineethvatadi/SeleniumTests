package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import AbstractComponents.AbstractComponents;

public class LandingPage_Refactor extends AbstractComponents {
	
	WebDriver driver;
	
	public LandingPage_Refactor(WebDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	//here driver for Findby comes from PageFactory and created method called initelements.construction of FindbY triggered
	//when we call initelements.
	
	//driver.findElement(By.id("userEmail")).sendKeys("vineethvatadi@gmail.com");
	//driver.findElement(By.cssSelector("input[id='userPassword']")).sendKeys("Satya@123");
	//driver.findElement(By.cssSelector("input[type='submit']")).click();
	
	@FindBy(id="userEmail")
	WebElement useremail;
	
	@FindBy(css="input[id='userPassword']")
	WebElement password;
	
	@FindBy(css="input[type='submit']")
	WebElement submitbtn;
	
	public ProductCatalouge_Refactor LoginApplication(String userEMail,String Password)
	{
		useremail.sendKeys(userEMail);
		password.sendKeys(Password);
		submitbtn.click();
		ProductCatalouge_Refactor productcat1 = new ProductCatalouge_Refactor(driver);
		return productcat1;
	}
	
	public void goTo()
	{
		driver.get("https://rahulshettyacademy.com/client");
	}
	
}
