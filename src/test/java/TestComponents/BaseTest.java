package TestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.foreign.Linker.Option;
import java.util.Properties;
import java.util.concurrent.TimeUnit;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import PageObjects.LandingPage;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {
	 
	public WebDriver driver;
	public LandingPage land; //declare globally so we can access this outside of this class along with 
	
	public WebDriver initilizeDriver() throws IOException
	{
		
		
		//properties class
		Properties prop = new Properties();
		FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"/src/main/java/Resources/GlobalData.properties");
		prop.load(fis);
		String browsername = prop.getProperty("browser");
		
		if(browsername.equalsIgnoreCase("chrome"))
		{
			ChromeOptions options = new ChromeOptions();
		WebDriverManager.chromedriver().setup();
		if(browsername.contains("headless"))
				{
		options.addArguments("headless");
				}
		driver  = new ChromeDriver(options);
		driver  = new ChromeDriver();
		
	}
		
		else if(browsername.equalsIgnoreCase("firefox"))
		{

}
		else if(browsername.equalsIgnoreCase("edge"))
		{
			
		}
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.manage().window().maximize();
		return driver;
}
	
	
	public String getScreenshot(String testCaseName,WebDriver driver) throws IOException
	{
		TakesScreenshot ts = (TakesScreenshot)driver;
		File source = ts.getScreenshotAs(OutputType.FILE);
		File file = new File(System.getProperty("user.dir") + "//reports//" + testCaseName + ".png");
		FileUtils.copyFile(source, file);
		return System.getProperty("user.dir") + "//reports//" + testCaseName + ".png";
	}
	
	
	@BeforeMethod(alwaysRun = true)
	public LandingPage launchApplication() throws IOException
	{
		 driver = initilizeDriver();
		 land = new LandingPage(driver);
			land.goTo();
			return land;
	}
	
	@AfterMethod(alwaysRun = true)
	public void Logout()
	{
		driver.close();
	}
}
