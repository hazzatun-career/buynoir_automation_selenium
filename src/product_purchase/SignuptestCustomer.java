package product_purchase;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import sell_pro_auth.reg_admin;
//import sell_pro_auth.login_admin;

public class SignuptestCustomer {

	public static void main(String[] args) {
		
		//int inc=login_admin.inc;
		String inc_s=reg_admin.inc_s;
		int i=1;
		String URL="https://buynoirtest"+inc_s+".buynoir.co/customer/register";
		
		System.setProperty("webdriver.chrome.driver", "C:\\selenium_webdriver\\chromedriver_win32\\chromedriver.exe");		WebDriver driver = new ChromeDriver();
		driver.get("https://buynoirtest"+inc_s+".buynoir.co/");
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		WebElement signup_cus= driver.findElement(By.cssSelector("span[class='dropdown-toggle'] span[class='name']"));
		signup_cus.click();

		WebElement signup_cus2= driver.findElement(By.xpath("//a[normalize-space()='Sign Up']"));
		signup_cus2.click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		//sign up page
		WebElement fname= driver.findElement(By.xpath("//input[@name='first_name']"));
		fname.sendKeys("Someone");
		WebElement lname= driver.findElement(By.xpath("//input[@name='last_name']"));
		lname.sendKeys("Customer");
		WebElement email= driver.findElement(By.xpath("//input[@name='email']"));
		email.sendKeys("buynoirtest.customer@yopmail.com");
		WebElement pass= driver.findElement(By.xpath("//input[@name='password']"));
		pass.sendKeys("12345678");
		WebElement conf_pass= driver.findElement(By.xpath("//input[@name='password_confirmation']"));
		conf_pass.sendKeys("12345678");
		WebElement sign_up_agree1= driver.findElement(By.xpath("//span[@class='checkbox']"));
		WebElement sign_up_agree= sign_up_agree1.findElement(By.xpath("//input[@id='checkbox2']"));
		sign_up_agree.click();
		
		WebElement signup_submit= driver.findElement(By.xpath("//button[normalize-space()='Register']"));
		signup_submit.click();
		
		 if(driver.getCurrentUrl().equals(URL)) {
		LogintestCustomer.main(args);
		 }
		 
		 else {
			 driver.close();
		 }
		 
		 
	}

}
