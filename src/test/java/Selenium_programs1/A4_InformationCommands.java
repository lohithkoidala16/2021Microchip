package Selenium_programs1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class A4_InformationCommands {
	
	public WebDriver driver;
	
	
  @Test (priority=2)
  public void gmail() {
	  	  
	  String str = driver.findElement(By.linkText("Gmail")).getText();
	  System.out.println(str);
	  
  }
   
  @Test (priority=1)
  public void searchbutton() {
	  
	  String str1 = driver.findElement(By.name("btnK")).getAttribute("value");
	  System.out.println(str1);
  }
  
  @Test (priority=3)
  public void image() {
	  
	  String str2 = driver.findElement(By.linkText("Images")).getText();
	  System.out.println(str2);
	  
  }
 
  
  

 @Test (priority=4)
  public void search() {
	  
	 String str4 = driver.findElement(By.id("ti6dpd")).getText();
	 System.out.println(str4);
	  
  }
  
  @Test (priority=5)
  public void iamfeelinglucky() {
	  
	  String str4 = driver.findElement(By.name("btnI")).getAttribute("value");
	  System.out.println(str4);
	  
  }
  
  @BeforeTest
  public void beforeTest() {
	  
	  WebDriverManager.chromedriver().setup();
	  driver = new ChromeDriver();
	  driver.get("https://www.google.com/");
	  driver.manage().window().maximize();
  }

  @AfterTest
  public void afterTest() {
  }

}
