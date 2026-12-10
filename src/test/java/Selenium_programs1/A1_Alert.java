package Selenium_programs1;

import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

import org.testng.annotations.BeforeTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;

public class A1_Alert {
	
	public WebDriver driver;
	
	
  @Test
  public void handlinalert() throws Exception  {
	  
	 //click on click me button 
	  driver.findElement(By.id("alertButton")).click();
	  
	  String str = driver.switchTo().alert().getText();
	  
	  System.out.println(str);
	  
	  Thread.sleep(3000);
	  
	  //handling alert
	  driver.switchTo().alert().accept();
	  
  }
  
  
  
  @BeforeTest
  public void beforeTest() {
	  
	  
	 WebDriverManager.chromedriver().setup();
	 driver = new ChromeDriver();
	 driver.get("https://demoqa.com/alerts");
	 driver.manage().window().maximize();
	 
	 
  }

 
  
  @AfterTest
  public void afterTest() {
	  
	  driver.quit();
  }

}

