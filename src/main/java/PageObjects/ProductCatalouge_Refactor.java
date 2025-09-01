package PageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import AbstractComponents.AbstractComponents;

public class ProductCatalouge_Refactor extends AbstractComponents{
	
	WebDriver driver;
	
	public ProductCatalouge_Refactor(WebDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	//List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));
	//By.cssSelector(".mb-3"))
	
	
	@FindBy(css=".mb-3")
	List<WebElement> products;
	
	//driver.findElement(By.cssSelector(".ng-animating")))
	
	@FindBy(css=".ng-animating")
	WebElement invis;
	
	By productsby = By.cssSelector(".mb-3");
	
	By addToCart = By.cssSelector(".card-body button:last-of-type");
	
	By toastmsg = By.cssSelector("#toast-container");
	
	By spinner = By.cssSelector(".ngx-spinner-overlay");
	
	public List<WebElement> getProductList()
	{
		waitForElementToAppear(productsby);
		return products;
	}
	
	public WebElement getProductByName(String ProductName) {
		WebElement prod = getProductList().stream().filter(product->
		product.findElement(By.cssSelector("b")).getText().equals(ProductName)).findFirst().orElse(null);
		return prod;
	}
	
	public void addProductToCart(String ProductName )
	{
		WebElement prod = getProductByName(ProductName);
		prod.findElement(addToCart).click();
		waitForElementToAppear(toastmsg);
		invisibilityOf(invis);
		invisibilityOfElementLocated(spinner);
		
	}
	
	
	
}
