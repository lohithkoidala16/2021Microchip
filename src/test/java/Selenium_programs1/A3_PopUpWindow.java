package Selenium_programs1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class A3_PopUpWindow {
	
	public WebDriver driver;
	
	
  @Test
  public void popupwindow () throws Exception{
	  
	 // click on separate window
	  driver.findElement(By.linkText("Open New Seperate Windows"));
	  Thread.sleep(3000);
	  
	  // click on OK button
	  driver.findElement(By.xpath("/html/body/div[1]/div/div/div/div[2]/div[2]/button")).click();
	  Thread.sleep(3000);
	   
	  
	  // come back to parent window
	  String backtoparentwindow = driver.getWindowHandle();
	  
	  // handle child window
	 for(String childwindowhandle : driver.getWindowHandles()) {
		 
		 //switch to child window
		 driver.switchTo().window(childwindowhandle);
		 
	 }
	 
	 driver.manage().window().maximize();
	 
	 Thread.sleep(3000);
	  
	  // click on blog button
	 driver.findElement(By.xpath("//*[@id=\"main_navbar\"]/ul/li[6]/a/span")).click();
	 
	 
	 //child window close
	 driver.close();
	 Thread.sleep(3000);
	 
	 // again switch focus back to parent window
	 driver.switchTo().window(backtoparentwindow);
	 Thread.sleep(3000);
	 
	 //click on home screen
	 driver.findElement(By.xpath("/html[1]/body[1]/header[1]/nav[1]/div[1]/div[2]/ul[1]/li[1]/a[1]")).click();
	 Thread.sleep(3000);

  }
  
  @BeforeTest
  public void beforeTest() {
	  
	  WebDriverManager.chromedriver().setup();
	  driver = new ChromeDriver();
	  driver.get("https://demo.automationtesting.in/Windows.html");
	  driver.manage().window().maximize();
	  
  }

  @AfterTest
  public void afterTest() {
  }

}

