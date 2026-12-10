package Selenium_programs1;

import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

import org.testng.annotations.BeforeTest;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;

public class A9_Enhancing_StudentQAform {

	public WebDriver driver;

	@Test
	public void improvement() throws Exception  {
		
		
         //Enter First name
		driver.findElement(By.id("firstName")).sendKeys("Lohith");
		  
		  //Enter Last name
		  driver.findElement(By.id("lastName")).sendKeys("Arya");
		  
		  //Enter Email
		  driver.findElement(By.id("userEmail")).sendKeys("Lohitharya111@gmail.com");
		Thread.sleep(3000);
		  
		  //Gender
		  driver.findElement(By.id("gender-radio-1")).click();
		  Thread.sleep(3000);
		  
		  //Mobile Number
		  driver.findElement(By.id("userNumber")).sendKeys("9966778800");
		  Thread.sleep(3000);
		  
		  //Calendar
		  driver.findElement(By.id("dateOfBirthInput")).click();
		  Thread.sleep(3000);
		  
		  //Selecting December
		new Select(driver.findElement(By.xpath("//select[@class='react-datepicker__month-select']"))).selectByVisibleText("December");
		  Thread.sleep(3000);
		  
          //Selecting year 1990		  
		  new Select(driver.findElement(By.xpath("//select[@class='react-datepicker__year-select']"))).selectByVisibleText("1990");
		  Thread.sleep(3000);
		  
		  //Click on dec 25 Date.
		  driver.findElement(By.xpath("//div[@aria-label='Choose Tuesday, December 25th, 1990']")).click();
		  Thread.sleep(8000);
		  
		  
		  
		  //Subjects
		  //subjectsContainer  is have to modify as Input for only this condition value to pick
		  driver.findElement(By.id("subjectsInput")).sendKeys("Maths");
		  driver.findElement(By.id("subjectsInput")).sendKeys(Keys.ENTER);
		  
		  Thread.sleep(3000);
		  
		 
		  
		  //hobbies
		  driver.findElement(By.id("hobbies-checkbox-3")).click();
		  Thread.sleep(3000);
		  
		  
		  //CurrentAddress
		  driver.findElement(By.id("currentAddress")).sendKeys("Hyderkona");
		  
		 
			  //Shift to Next as "TAB" works
			  driver.findElement(By.id("currentAddress")).sendKeys(Keys.TAB);
			  
			  
			  
			  //Selecting state 
			  driver.switchTo().activeElement().sendKeys("NCR");
			  
			  
			  //Pickup Down listed Value(NCR)
			  driver.switchTo().activeElement().sendKeys(Keys.TAB);
			  
			  // Shift to Next as "TAB" works--->City
			  driver.switchTo().activeElement().sendKeys(Keys.TAB); 
			  Thread.sleep(5000);
			  
			  //Selecting City 
			  driver.switchTo().activeElement().sendKeys("Noida");
			  driver.switchTo().activeElement().sendKeys(Keys.TAB);
			  
			  driver.switchTo().activeElement().sendKeys(Keys.TAB); 
			  Thread.sleep(5000);
			  
			  //Click on Submit button
			  driver.findElement(By.xpath("//button[@id='submit']")).click();
			  Thread.sleep(3000);
			  
			  //Finally click on Close button
			  driver.findElement(By.id("closeLargeModal")).click();
			  Thread.sleep(5000);
			 
	}
	
	
	@BeforeTest
	public void openurl() throws Exception {

		WebDriverManager.firefoxdriver().setup();
		driver = new FirefoxDriver();
		  driver.get("https://demoqa.com/automation-practice-form");
		Thread.sleep(3000);
		  driver.manage().window().maximize();
		 

	}

	@AfterTest
	public void ending() {

		
	}

}
