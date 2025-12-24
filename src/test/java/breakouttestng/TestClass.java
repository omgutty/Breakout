package breakouttestng;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import helper.Utility;

public class TestClass {
	WebDriver driver;
	
	@BeforeMethod
	public void open() {
		 driver= Utility.startBrowser("Chrome","https://freelance-learn-automation.vercel.app/login");
	}

	
	//Pass below data provider in Test 
	//To use Excel data= GetSignUpDataFromExcel
	//To use hard coded data= Logindata
	
	@Test (dataProvider = "GetSignUpDataFromExcel", dataProviderClass = getdatafromDP.class)
	public void Loginfree(String username, String emailid, String password, String Interests,String gender,String state, String Hobbies)
	{
		driver.findElement(By.xpath("//a[normalize-space()='New user? Signup']")).click();
		driver.findElement(By.xpath("//input[@id='name']")).sendKeys(username);
		driver.findElement(By.xpath("//input[@id='email']")).sendKeys(emailid);
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys(password);
		driver.findElement(By.xpath("//label[normalize-space()='"+Interests+"']")).click();	
		
		//selecting the radio button as per the data provider input 
		//we can avoid this by creating xpath with text also
		if (gender.equalsIgnoreCase("Male")) {
			driver.findElement(By.xpath("//input[@id='gender1']")).click();
		}else if(gender.contentEquals("Female")) {
			driver.findElement(By.xpath("//input[@id='gender2']")).click();
		}
		
		//Selecting the state drop down as per the data provider input
		WebElement dropdown= driver.findElement(By.xpath("//select[@id='state']"));
		Select sel= new Select(dropdown);
		sel.selectByVisibleText(state);
		
		//clicking on the Hobbies as per the data provider.
		driver.findElement(By.xpath("//option[@value='"+Hobbies+"']")).click();
		
		//Scrolling down  un-till  sign up button visible 
		Actions act= new Actions(driver);
		act.scrollToElement(driver.findElement(By.xpath("//button[normalize-space()='Sign up']"))).perform();
		
		//Clicking on the signup button 
		driver.findElement(By.xpath("//button[normalize-space()='Sign up']")).click();
		
		//Wait untill confirmation popup appear on sign in page 
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(30));
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[contains(text(),'Signup successfully, Please login!')]")));
		
		//Capture the confirmation message - user successfully created 
		String confimration_message=driver.findElement(By.xpath("//div[contains(text(),'Signup successfully, Please login!')]")).getText();
		
		//captured message asserting 
		Assert.assertEquals(confimration_message, "Signup successfully, Please login!");
		
		//capturing the Login url after user creation and asserting 
		String URL =driver.getCurrentUrl();
		Assert.assertEquals("https://freelance-learn-automation.vercel.app/login", URL);
		 
		
	}
	
	@Test (dataProvider="gettingvalidloginANDpassword", dataProviderClass = getdatafromDP.class)
	public void signin(String emailid, String password) {
		
		driver.findElement(By.xpath("//input[@id='email1']")).sendKeys(emailid);
		driver.findElement(By.xpath("//input[@id='password1']")).sendKeys(password);
		driver.findElement(By.xpath("//button[normalize-space()='Sign in']")).click();
		
		
		
	}
	
	@AfterMethod
	public void close() throws InterruptedException {
		Thread.sleep(2000);
		driver.quit();
	}
		
	
	
		
	}


