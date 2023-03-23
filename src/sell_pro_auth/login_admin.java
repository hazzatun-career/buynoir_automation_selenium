package sell_pro_auth;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import catalog_admin.CategoryAdd;


public class login_admin {
	
	//public static int inc= reg_admin.inc;
	//public static String inc_s= reg_admin.inc_s;
	public static String inc_s= "rBwwb";
	public static WebDriver driver=null;
	
	
	public static void main(String[] args) {
		String URL=inc_s+".buynoir.co/admin/login";
		  System.setProperty("webdriver.chrome.driver", "C:\\selenium_webdriver\\chromedriver_win32\\chromedriver.exe");
			 driver = new ChromeDriver();
			driver.get("https://buynoir.co/en");
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
			
			WebElement signin_admin2= driver.findElement(By.linkText("Got it!"));
			signin_admin2.click();
			
			//WebElement signup_admin1= driver.findElement(By.xpath("//a[@class='meanmenu-reveal']"));
			//signup_admin1.click();
			
			driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

			WebElement signin_admin= driver.findElement(By.linkText("Sign In"));
			signin_admin.click();
			driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

			WebElement email_logn= driver.findElement(By.xpath("//input[@type='text']"));
			email_logn.sendKeys(inc_s+"@yopmail.com");
			WebElement email_logn_click= driver.findElement(By.xpath("//button[normalize-space()='Enter your shop']"));
			email_logn_click.click();
			WebElement pass_logn= driver.findElement(By.xpath("//input[@placeholder='Password']"));
			pass_logn.sendKeys("12345678");
			WebElement pass_logn_click= driver.findElement(By.xpath("//button[normalize-space()='Sign-In Now']"));
			pass_logn_click.click();
			
			if(driver.getCurrentUrl().equals(URL)) {
				reg_admin.main(args);	
			}
			else {
				
			}
			//driver.close();
		
			

	}
	


}
