package Selenium_programs1;

import java.io.File;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class A5_Screenshots {
	
	public WebDriver driver;
	
	
  @Test
  public void screenshots() throws Exception {
	  
	 String str = "mahi";
	 
	  File srcFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	 org.openqa.selenium.io.FileHandler.copy(srcFile, new File("C:\\\\Users\\\\gudal\\\\OneDrive\\\\Desktop\\\\screeshot\\\\"+str+".png"));
	 
	 Thread.sleep(3000);
	 
	// String str1 = "Balu";
	// File srcFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	// FileHandler.copy(srcFile, new File("C:\\Users\\gudal\\OneDrive\\Desktop\\screenshot\\"+str1+".png"));
	 
	 String str2 = "gmail";
	 File srcFile2 = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	 FileHandler.copy(srcFile2, new File("C:\\Users\\gudal\\OneDrive\\Desktop\\Screen\\"+str2+".png"));
	 
	 //String str2 = "image";
	 
	  //File srcFile1 = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	// org.openqa.selenium.io.FileHandler.copy(srcFile1, new File("C:\\\\Users\\\\gudal\\\\OneDrive\\\\Desktop\\\\screeshot\\\\"+str1+".png"));
	 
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

