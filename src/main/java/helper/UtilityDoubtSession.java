package helper;

import java.util.Date;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

public class UtilityDoubtSession 
{
	
	
	public static Date getCurrentDateTime()
	{
		
		Date d=new Date();
		
		System.out.println(d);
		
		return d;
	
	}
	
	public static int randomMethod1()
	{
		
		return 1;
	}
	
	
	public static double randomMethod3()
	{
		
		return 1.1;
	}
	
	
	public static boolean randomMethod4()
	{
		
		return false;
	}
	
	public static String randomMethod5()
	{
		
		return "Mukesh";
	}
	
	
	
	public static void selectValuesFromList(WebDriver driver,String xpathExp,String valuesToSelect,String year,String month)
	{
		
		boolean status=true;
		
		while(status)
		{
				
			String yearText=driver.findElement(By.className("ui-datepicker-year")).getText();
			
			String monthText=driver.findElement(By.className("ui-datepicker-month")).getText();
			
			if(yearText.equalsIgnoreCase(year) && monthText.equalsIgnoreCase(month))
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
			else
			{
				driver.findElement(By.xpath("//span[text()='Next']")).click();
			}
			
			
		}
		
		
		
		
		
	
		
		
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
	

	// rule of 30 
	
		// Utility to upload a file
		
		
	
	public static void uploadFiles(WebDriver driver,String fileName)
	{
		// complete this if I pass filename it should take from testdata folder and upload
	}

	public static WebDriver startBrowser(String appUrl)
	{
		WebDriver driver=new ChromeDriver();
		
		driver.get(appUrl);
		
		return driver;
	}
	
	public static WebDriver startBrowser(String browser,String appUrl)
	{
		
		WebDriver driver=null;
		
		if(browser.equalsIgnoreCase("Chrome"))
		{
			driver=new ChromeDriver();
		}
		else if(browser.equalsIgnoreCase("Firefox"))
		{
			driver=new FirefoxDriver();
		}
		else if(browser.equalsIgnoreCase("Edge"))
		{
			driver=new EdgeDriver();
		}
		else if(browser.equalsIgnoreCase("Safari"))
		{
			driver=new SafariDriver();
		}
		else
		{
			System.out.println("Sorry - Currently we support only Chrome, Firefox, Edge, Safari Browser");
		}
		
		driver.get(appUrl);
		
		return driver;
		
	}
	
	
	

}
