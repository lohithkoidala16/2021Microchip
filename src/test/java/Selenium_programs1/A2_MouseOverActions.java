package Selenium_programs1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class A2_MouseOverActions {
	
	public WebDriver driver;
	private Actions action;
	
	
	
	
  @Test
  public void mouseover() throws Exception {
	  
	  action = new Actions(driver);
	  
	  
	  
	 WebElement ele = driver.findElement(By.linkText("SwitchTo"));
	 
	 //action command
	 action.moveToElement(ele).build().perform();
	 
	 Thread.sleep(3000);
	  
	 driver.findElement(By.linkText("Windows")).click();
	 
	 Thread.sleep(3000);

  }
  
  @BeforeTest
  public void beforeTest() {
	  
	  WebDriverManager.edgedriver();
	  driver = new EdgeDriver();
	  driver.get("https://demo.automationtesting.in/Register.html");
	  driver.manage().window().maximize();
	  
  }

  @AfterTest
  public void afterTest() {
  }

}

