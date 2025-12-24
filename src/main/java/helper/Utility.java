package helper;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Utility {
	// rule of 30
	// Utility to upload a file
	
	//this method will highlight the element while execution this is java script executor method - given by Mukesh 
	
	
	
	public static WebElement highLightElement(WebDriver driver, WebElement element)
	{
		JavascriptExecutor js=(JavascriptExecutor)driver; 
	
		js.executeScript("arguments[0].setAttribute('style', 'background: pink; border: 2px solid red;');", element);
	
		try 
		{
		Thread.sleep(200);
		} 
		catch (InterruptedException e) {
	
		System.out.println(e.getMessage());
		} 
	
		js.executeScript("arguments[0].setAttribute('style','border: solid 2px black');", element); 
		
		return element;

	}
	
	
	public static void captureScreenshot(WebDriver driver)
	{
		
		try 
		{
			
			FileHandler.copy(((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE), new File(System.getProperty("user.dir")+"/Screenshots/Screenshot_"+Utility.getCurrentDateTime()+".png"));
			
			System.out.println("Captured Screenshot "+System.getProperty("user.dir")+"/Screenshots/Screenshot_"+Utility.getCurrentDateTime()+".png");
			
			
			
		} catch (IOException e) 
		{
			System.out.println("Failed To Capture Screenshot "+e.getMessage());
		}
		
		
	}
	
	
	public static String captureScreenshotwithstringreturn(WebDriver driver) {
	    String screenshotPath = "";
	    try {
	        screenshotPath = System.getProperty("user.dir") + "/Screenshots/Screenshot_" + Utility.getCurrentDateTime() + ".png";

	        FileHandler.copy(
	            ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE),
	            new File(screenshotPath));

	        System.out.println("Captured Screenshot " + screenshotPath);

	        return screenshotPath;  
	    } catch (IOException e) {
	        System.out.println("Failed To Capture Screenshot: " + e.getMessage());
	        return null;  
	    }
	}

	
	public static String getalerttest(WebDriver driver) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		Alert alt=wait.until(ExpectedConditions.alertIsPresent());
		String s=alt.getText();
		alt.accept();
		return s;
	}
	
	public static String getalerttestDismiss(WebDriver driver) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		Alert alt=wait.until(ExpectedConditions.alertIsPresent());
		String s=alt.getText();
		alt.dismiss();
		return s;
	}
	
	public static String getCurrentDateTime()
	{
		Date currentDate=new Date();
		
		SimpleDateFormat currentDateFormat=new SimpleDateFormat("dd_MM_yyyy_HH_mm_ss_SS");
		
		String date=currentDateFormat.format(currentDate);
		
		return date;
		
	}
	

	
	public static void selectValuesFromList(WebDriver driver,String xpathExp,String valuesToSelect)
	{
		
	 List<WebElement> allElements=driver.findElements(By.xpath(xpathExp));
		
		for(WebElement ele:allElements)
		{
			String elementText=ele.getText();
			
			System.out.println("Current Values Are "+elementText);
			
			if(elementText.equalsIgnoreCase(valuesToSelect))
			{
				ele.click();
				
				break;
			}
		}
		
		
	}
	
	public static void selectValuesFromList(WebDriver driver,By element,String valuesToSelect)
	{
		
	 List<WebElement> allElements=driver.findElements(element);
		
		for(WebElement ele:allElements)
		{
			String elementText=ele.getText();
			
			System.out.println("Current Values Are "+elementText);
			
			if(elementText.equalsIgnoreCase(valuesToSelect))
			{
				ele.click();
				
				break;
			}
		}
		
		
	}
	
	//filemoved or not and comparing 

	/*
	public static void filepresent(File destFile) {

		boolean success = file.renameTo(destFile);
		if (success) {
	        System.out.println("File moved to " + destFile.getAbsolutePath());
	    } else {
	        System.out.println("Failed to move the file: " + file.getName());
	    }
	}
*/
	
	//Trim the word after spliting : 
	public static String Trimword (String text) {
		String[] parts = text.split(":");
		String aftrim=parts[1].trim();
		return aftrim;
	}
	
	//comparing the string 
	public static void comparestring(String actual, String expected)
	{
		if (actual.equalsIgnoreCase(expected)) {
			System.out.println(actual+":   is matched : Pass");
		}else {
			System.out.println(actual +":  is not matched: Fail ");
		}
	}
	
	//URL containing the string 
	public static void URLcontainsstring(String actual,String expected) {
		if (actual.contains(expected)) {
			System.out.println("Pass: URL contains "+expected+" Word");
		}
		else {
			System.out.println("Fail: URL does not contains"+expected+"  word");
		}
	}
	
	//Title containing the string 
	public static void Titlecontainstring(String actualtitle, String containstring) {
		if (actualtitle.contains(containstring)) {
			System.out.println("Pass: Title contains"+containstring+"  Word");
		}else {
			System.out.println("Fail: Title does not contains "+containstring+" Word");
		}
	}
	
	
	
	

	public static void uploadFilesusingXpath(WebDriver driver, String filepath,String xp) 
	{
		// complete this if I pass filename it should take from testdata folder and
		// upload
		
		driver.findElement(By.xpath(xp)).sendKeys(System.getProperty("user.dir")+filepath);
	}
	
	public static void uploadfile(WebDriver driver, String filepath,By element) 
	{
		driver.findElement(element).sendKeys(System.getProperty("user.dir")+filepath);
		
	}
	public static void findandsendkey(WebDriver driver,By ele,String sendkeyvalue) {
		driver.findElement(ele).sendKeys(sendkeyvalue);
	}
	
	public static void findandclick(WebDriver driver, String xpath) {
		driver.findElement(By.xpath(xpath)).click();
	}
	
	/*
	 * public static void selectValuesFromList(WebDriver driver, String xpath,String
	 * value) {
	 * 
	 * }
	 * 
	 * public static void selectValuesFromList(WebDriver driver, By elementh,String
	 * value) {
	 * 
	 * }
	 */
	
	
	public static WebDriver startBrowser(String appUrl) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
		driver.manage().timeouts().scriptTimeout(Duration.ofSeconds(30));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		

		driver.get(appUrl);

		return driver;
	}

	public static WebDriver startBrowser(String browser, String appUrl) {
		WebDriver driver = null;

		try {
			if (browser.equalsIgnoreCase("Chrome")) {
				driver = new ChromeDriver();
			} else if (browser.equalsIgnoreCase("Firefox")) {
				driver = new FirefoxDriver();
			} else if (browser.equalsIgnoreCase("Edge")) {
				driver = new EdgeDriver();
			} else if (browser.equalsIgnoreCase("Safari")) {
				driver = new SafariDriver();
			} else {
				System.out.println("Sorry - Currently we support only Chrome, Firefox, Edge, Safari Browser");
			}
			driver.manage().window().maximize();
			
		} catch (Exception e) {
			System.out.println("Some exception occurred while launching the browser: " + e.getMessage());
		}
		if (driver != null) {
			driver.get(appUrl);
			driver.manage().window().maximize();
			driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
			driver.manage().timeouts().scriptTimeout(Duration.ofSeconds(30));
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			
		}
		
		return driver;

	}

}
