package product_purchase;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class setBillingAddress {

	public static void main(String[] args) {
		LogintestCustomer.main(args);
		WebDriver cus= LogintestCustomer.driver;//for logged in user
		cus.get("https://buynoirtest"+LogintestCustomer.inc_s+".buynoir.co/");
		
		WebElement profile_icon= cus.findElement(By.xpath("//i[@class='las la-user']")); //following mane selected er next and preceding mane previous
		profile_icon.click(); 
		WebElement profile= cus.findElement(By.xpath("//a[normalize-space()='Profile']")); 
		profile.click();
		WebElement address_click= cus.findElement(By.xpath("//a[normalize-space()='Address']")); 
		address_click.click(); 
		WebElement address= cus.findElement(By.xpath("//a[normalize-space()='Add Address']")); 
		address.click(); 
		
		//address form
		WebElement cName= cus.findElement(By.xpath("//input[@name='company_name']")); 
		cName.sendKeys("RootNext Solution"); 
		WebElement fname= cus.findElement(By.xpath("//input[@name='first_name']")); 
		fname.sendKeys("Firts Name"); 
		WebElement lName= cus.findElement(By.xpath("//input[@name='last_name']")); 
		lName.sendKeys("Last Name"); 
		WebElement sAddress= cus.findElement(By.xpath("//input[@id='address1']")); 
		sAddress.sendKeys("167 House a4 mirpur DOHS, Dhaka"); 
		Select country= new Select(cus.findElement(By.xpath("//select[@id='country']"))); 
		country.selectByVisibleText("Bangladesh"); 
		WebElement state= cus.findElement(By.xpath("//input[@id='state']")); 
		state.sendKeys("BD"); 
		WebElement city= cus.findElement(By.xpath("//input[@name='city']")); 
		city.sendKeys("Dhaka"); 
		WebElement postal_code= cus.findElement(By.xpath("//input[@name='postcode']")); 
		postal_code.sendKeys("1216"); 
		WebElement phone= cus.findElement(By.xpath("//input[@name='phone']")); 
		phone.sendKeys("135792459"); 
		//address form end
		
		
		WebElement save_address= cus.findElement(By.xpath("//input[@value='Save Address']")); 
		save_address.click(); 
		
		
		
	}

}
