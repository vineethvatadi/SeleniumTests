package Vineeth;

import java.io.File;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ReportsDemo {
	
	   ExtentReports extent;

	@Test
	public void Demo()
	{
		extent.createTest("Demo");
	WebDriverManager.chromedriver().setup();
	WebDriver driver = new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	driver.manage().window().maximize();
	driver.get("https://rahulshettyacademy.com/client");
	System.out.println(driver.getTitle());
	driver.close();
	extent.flush();
}
	
	
   @BeforeTest
   public void ReporterUtility()
   {
	  
       String path = System.getProperty("user.dir")+"\\report\\index.html";
     //user.dir indicates that project level and creates folder with reporter
	   ExtentSparkReporter reporter = new ExtentSparkReporter(path);
	   reporter.config().setReportName("Web Automation Results");
	   reporter.config().setDocumentTitle("Test Results");
	   
	    extent = new ExtentReports();
	   extent.attachReporter(reporter);
	   extent.setSystemInfo("Tester", "Vineeth");
	      
   }
   } 

