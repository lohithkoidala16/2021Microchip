package Selenium_programs1;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class A7_GetOptions {
	
	public WebDriver driver;
	
	
  @Test
  public void getoptions() {
	  
 List<WebElement> allvalues = new Select(driver.findElement(By.id("daybox"))).getOptions();

 //print all values from A to Z
for (int i=0; i<allvalues.size(); i++) {
	
	System.out.println(allvalues.get(i).getText());
	
	// checking comparison with equalIgnornaceCase or contains(ValidationProsperctive)
	
	if (allvalues.get(i).getText().contains("3")) {
		
		System.out.println(allvalues.get(i).getText());
		System.out.println("Day its there passed");
		
		
	} 
	else {
		
		System.out.println("Not Matches");

	}
}
  }
  @BeforeTest
  public void beforeTest() {
	  
	  WebDriverManager.firefoxdriver().setup();
	  driver = new FirefoxDriver();
	  driver.get("https://demo.automationtesting.in/Register.html");
	  driver.manage().window().maximize();
  }

  @AfterTest
  public void afterTest() {
  }

}
