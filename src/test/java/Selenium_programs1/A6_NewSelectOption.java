package Selenium_programs1;

import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

import org.testng.annotations.BeforeTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;

public class A6_NewSelectOption {
	public WebDriver driver;
	
	
	
	
  @Test
  public void Selectoption() {
	  WebElement ele = driver.findElement(By.xpath("//*[@id=\"basicBootstrapForm\"]/div[11]/div[2]/select"));
	  System.out.println(ele.getText());
	  
	  if(ele.getText().equalsIgnoreCase("Month")) {
		  System.out.println("Passed");
	  }
	  
	  else {
		  System.out.println("Failed");
	  }
	  
	  
	  
	  
  }
  
  
  @BeforeTest
  public void beforeTest() {
	  WebDriverManager.chromedriver().setup();
	  driver=new ChromeDriver();
	  driver.get("https://demo.automationtesting.in/Register.html");
	  driver.manage().window().maximize();
	  
	  
	  
	  
	  
	  
  }

  @AfterTest
  public void afterTest() {
  }

}
