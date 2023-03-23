package erase_shop;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import sell_pro_auth.reg_admin;

public class erase_shop_sa {
	
	public static void main(String[] args) {
	//	int inc=reg_admin.inc;
		//int inc=
		 System.setProperty("webdriver.chrome.driver", "C:\\selenium_webdriver\\chromedriver_win32\\chromedriver.exe");
		 WebDriver driver = new ChromeDriver();
		driver.get("https://buynoir.co/super/login");
		driver.manage().window().maximize();
		
		//WebElement signup_admin1= driver.findElement(By.xpath("//a[@class='meanmenu-reveal']"));
		//signup_admin1.click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		WebElement email_logn= driver.findElement(By.xpath("//input[@id='email']"));
		email_logn.sendKeys("shahin2k5@gmail.com");
		WebElement pass_logn= driver.findElement(By.xpath("//input[@id='password']"));
		pass_logn.sendKeys("admin##@@12");
		WebElement pass_logn_click= driver.findElement(By.xpath("//button[normalize-space()='Sign In']"));
		pass_logn_click.click();
		WebElement search_field= driver.findElement(By.id("search-field"));
		search_field.click();
		//search_field.sendKeys("buynoirtest"+inc+"@yopmail.com");
		search_field.sendKeys(Keys.RETURN);
		//WebElement delete_email= driver.findElement(By.xpath("//span[@class='icon trash-icon']"));
		//delete_email.click();
		
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		WebElement email_logot= driver.findElement(By.xpath("//span[normalize-space()='Fakrul Islam Shahin']"));
		email_logot.click();
		WebElement email_logot_bt= driver.findElement(By.xpath("//a[normalize-space()='Logout']"));
		email_logot_bt.click();
		//driver.close();

	}

}
