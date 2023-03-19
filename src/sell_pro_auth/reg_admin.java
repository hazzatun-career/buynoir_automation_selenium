package sell_pro_auth;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.*;

public class reg_admin {
	public static int inc=58;
	public static String inc_s="fiftyeight";
	public static void main(String[] args) {
		
		  System.setProperty("webdriver.chrome.driver", "C:\\selenium_webdriver\\chromedriver_win32\\chromedriver.exe");
			WebDriver driver = new ChromeDriver();
			driver.get("https://buynoir.co/en");
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

			WebElement signup_admin2= driver.findElement(By.linkText("Got it!"));
			signup_admin2.click();
			
			//WebElement signup_admin1= driver.findElement(By.xpath("//a[@class='meanmenu-reveal']"));
			//signup_admin1.click();
			
			driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
			
			WebElement signup_admin= driver.findElement(By.linkText("Sign Up"));
			signup_admin.click();
			
			driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
			WebElement email= driver.findElement(By.xpath("//input[@placeholder='Email Address']"));
			email.sendKeys("buynoirtest"+inc+"@yopmail.com");
			WebElement pass= driver.findElement(By.xpath("//input[@placeholder='Password']"));
			pass.sendKeys("12345678");
			WebElement conf_pass= driver.findElement(By.xpath("//input[@placeholder='Confirm Password']"));
			conf_pass.sendKeys("12345678");
			WebElement reg_step1= driver.findElement(By.xpath("//form[@data-vv-scope='step-one']//button[@class='btn default-btn']"));
			reg_step1.click();
			
			driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
			WebElement fname= driver.findElement(By.xpath("//input[@placeholder='First Name']"));
			fname.sendKeys("Abu Rashid");
			WebElement lname= driver.findElement(By.xpath("//input[@placeholder='Last Name']"));
			lname.sendKeys("Admin");
			WebElement phone_no= driver.findElement(By.xpath("//input[@placeholder='Phone Number']"));
			phone_no.sendKeys("12345678");
			WebElement reg_step2= driver.findElement(By.xpath("//button[normalize-space()='Ok, Next']"));
			reg_step2.click();
			
			driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
			WebElement store_name= driver.findElement(By.xpath("//input[@placeholder='Store Name']"));
			store_name.sendKeys("buynoirtest"+inc_s);
			Select pro_cat= new Select(driver.findElement(By.xpath("//select[@name='productcategory']")));
			pro_cat.selectByIndex(3);
			WebElement new_old= driver.findElement(By.xpath("//label[normalize-space()='Just starting']"));
			new_old.click();
		//	WebElement new_old2= driver.findElement(By.xpath("//label[normalize-space()='Already established and moving my stuff here']"));
			//new_old2.click();
			driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
			WebElement reg_step3= driver.findElement(By.xpath("//button[normalize-space()='Create Store']"));
			reg_step3.click();

	}

}
