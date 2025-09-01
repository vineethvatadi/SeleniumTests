package PageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import AbstractComponents.AbstractComponents;

public class CartPage extends AbstractComponents {
	
WebDriver driver;
	
	public CartPage(WebDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css=".cartSection h3")
	List<WebElement> items;
	
	@FindBy(css=".totalRow button")
	WebElement checkoutpagebtn;
	
	public Boolean verifyCartDisplay(String ProductName )
	{
		Boolean match = items.stream().anyMatch(item-> item.getText().equals(ProductName));
		return match;
	}
	
	public void goToCheckoutPage()
	{
		checkoutpagebtn.click();
	}

}
