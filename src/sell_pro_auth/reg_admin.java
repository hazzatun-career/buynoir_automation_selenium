package sell_pro_auth;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.Random;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.*;

public class reg_admin {
	 private static final Random random = new Random();

	 public static String generateString(int length) {
	        // Set allowed characters - Create new string to fill - Generate the string - Return string
	        char[] chars = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
	        StringBuilder sb = new StringBuilder();
	        for (int i = 0; i < length; i++) {
	            char c = chars[random.nextInt(chars.length)];
	            sb.append(c);
	        }
	        return sb.toString();
	    }
	
	//public static int inc=01;
	//public static String inc_s="buynoirtestone";
	public static String inc_s=generateString(5);
	public static void main(String[] args) {
	   // String randomStr = RandomStringUtils.randomAlphabetic(20);

		String pass="12345678";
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
			WebElement email_add= driver.findElement(By.xpath("//input[@placeholder='Email Address']"));
			email_add.sendKeys(inc_s+"@yopmail.com");
			WebElement passw= driver.findElement(By.xpath("//input[@placeholder='Password']"));
			passw.sendKeys(pass);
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
			store_name.sendKeys(inc_s);
			Select pro_cat= new Select(driver.findElement(By.xpath("//select[@name='productcategory']")));
			pro_cat.selectByIndex(3);
			WebElement new_old= driver.findElement(By.xpath("//label[normalize-space()='Just starting']"));
			new_old.click();
		//	WebElement new_old2= driver.findElement(By.xpath("//label[normalize-space()='Already established and moving my stuff here']"));
			//new_old2.click();
			driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
			WebElement reg_step3= driver.findElement(By.xpath("//button[normalize-space()='Create Store']"));
			reg_step3.click();
			
			
			
			try (FileWriter fw = new FileWriter("C:\\selenium_webdriver\\email_list.txt", true);
					 BufferedWriter bw = new BufferedWriter(fw)) {

					bw.write("Email is:"+inc_s+"@yopmail.com---- and Password is:"+pass);
					bw.newLine();   // add new line, System.lineSeparator()

			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}   

	}

}
