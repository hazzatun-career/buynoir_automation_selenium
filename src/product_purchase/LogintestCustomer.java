package product_purchase;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import sell_pro_auth.reg_admin;

public class LogintestCustomer {
	public static WebDriver driver;
	public static String  inc_s= reg_admin.inc_s;
	public static void main(String[] args) {
		
		//int inc=21;
		//String inc_s="twentyone";
		
		System.setProperty("webdriver.chrome.driver", "C:\\selenium_webdriver\\chromedriver_win32\\chromedriver.exe");		driver = new ChromeDriver();
		driver.get("https://buynoirtest"+inc_s+".buynoir.co/customer/login");
		
		//login
		WebElement email= driver.findElement(By.xpath("//input[@name='email']"));
		email.sendKeys("buynoirtest.customer@yopmail.com");
		WebElement pass= driver.findElement(By.xpath("//input[@id='password']"));
		pass.sendKeys("12345678");
		WebElement signin_submit= driver.findElement(By.xpath("//button[normalize-space()='Sign In']"));
		signin_submit.click();
		//login end
		
		//logout
//		WebElement signin_cus= driver.findElement(By.cssSelector("span[class='dropdown-toggle'] span[class='name']"));
//		signin_cus.click();
		
//		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
//
//		WebElement logout= driver.findElement(By.xpath("//a[normalize-space()='Logout']"));
//		logout.click();
		//logout end
		
		//forgot password
		
//		WebElement fpass= driver.findElement(By.xpath("//a[normalize-space()='Forgot Password?']"));
//		fpass.click();
//		
//		WebElement femail= driver.findElement(By.xpath("//input[@name='email']"));
//		femail.sendKeys("buynoirtest.customer@yopmail.com");
//		
//		WebElement fget_email_noti= driver.findElement(By.xpath("//button[normalize-space()='Send Password Reset Email']"));
//		fget_email_noti.click();

		//check confirmation email
		
		
//		driver.get("https://yopmail.com/en/");
//		WebElement yopmail_check= driver.findElement(By.xpath("//input[@id='login']"));
//		yopmail_check.sendKeys("buynoirtest.customer@yopmail.com");
//		
//		WebElement yopmail_check_button= driver.findElement(By.xpath("//i[@class='material-icons-outlined f36']"));
//		yopmail_check_button.click();
		
	
		//check confirmation email end
			
		//forgot password end
		
		//re-login
//		driver.get("https://buynoirtest"+inc_s+".buynoir.co/customer/login");
//		email.sendKeys("buynoirtest.customer@yopmail.com");
//		pass.sendKeys("12345678");
//		signin_submit.click();
		//re-login
		

		//driver.close();
		
	}

}
