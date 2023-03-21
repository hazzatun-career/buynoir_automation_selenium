package product_purchase;


import java.util.concurrent.TimeUnit;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;


public class purchase_customer_reg {

	public static void main(String[] args) {
		LogintestCustomer.main(args);
		WebDriver cus= LogintestCustomer.driver;//for logged in user
		String inc_s=LogintestCustomer.inc_s;
		
		for(int i=1; i<3; i++) {
			
		cus.get("https://buynoirtest"+inc_s+".buynoir.co/");
		//direct buy
		WebElement pro_click= cus.findElement(By.xpath("//a[@title='simple"+i+"']"));
		// JavascriptExecutor executor = (JavascriptExecutor) cus;
		 //   executor.executeScript("arguments[0].click();", pro_click);
		pro_click.click();

		WebElement buyNow= cus.findElement(By.xpath("//button[normalize-space()='Buy Now']"));
		buyNow.click(); 

		WebElement bill_addr= cus.findElement(By.xpath("(//label[@class='radio-container'])[1]"));
		bill_addr.click(); 
		
		WebElement continue_butt= cus.findElement(By.xpath("//button[@id='checkout-address-continue-button']"));
		continue_butt.click(); 
		
		
		//shipping method
		if(i==1) {
		//flat_rate
		cus.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		WebElement flat_rate= cus.findElement(By.xpath("//label[input[@id='flatrate_flatrate']]/span"));
		flat_rate.click(); 
		}
		else {
		//free
		cus.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		WebElement free_rate= cus.findElement(By.xpath("//label[input[@id='free_free']]/span"));
		free_rate.click(); 
		}
		
		WebElement ship_butt= cus.findElement(By.xpath("//button[@id='checkout-shipping-continue-button']"));
		ship_butt.click();
		
		//payment method
	
		if(i==1){
			//cash_on
		WebElement cash_sel= cus.findElement(By.xpath("//label[input[@id='cashondelivery']]/span"));
		cash_sel.click(); 
		}
		
		else {
		//money_transfer
		WebElement tran_sel= cus.findElement(By.xpath("//label[input[@id='moneytransfer']]/span"));
		tran_sel.click(); 
		}

		WebElement st_butt= cus.findElement(By.xpath("//button[@id='checkout-payment-continue-button']"));
		st_butt.click();
		//place order
		WebElement co_butt= cus.findElement(By.xpath("//button[@id='checkout-place-order-button']"));
		co_butt.click();

		}
	
		//cus.close();
	}

}
