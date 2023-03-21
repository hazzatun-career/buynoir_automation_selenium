package catalog_admin;

import java.util.Random;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import sell_pro_auth.login_admin;
import sell_pro_auth.reg_admin;



public class CategoryAdd {
	public static int inc= login_admin.inc;
	public static WebDriver driver=null;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		
		
		String URL="https://buynoirtest"+reg_admin.inc_s+".buynoir.co/admin/catalog/categories";
		login_admin.main(args);
		
		for(int i=1; i<4; i++) {
		
		
		 driver=login_admin.driver;
	    driver.get(URL);
	//	WebElement catalog= driver.findElement(By.xpath("//div[@class='action-list']//div[1]//span[1]"));
	//	catalog.click();
	//	WebElement catalog_cat= driver.findElement(By.xpath("//div[@class='content-wrapper buynoir-inside-container buynoir-content']"));
	//	catalog_cat.click();
		WebElement createCate= driver.findElement(By.linkText("Add Category"));
		createCate.click();
		WebElement cate_name= driver.findElement(By.id("name"));
		cate_name.sendKeys("category one-"+i);
		Select select_v_inMenu= new Select(driver.findElement(By.id("status")));
		select_v_inMenu.selectByVisibleText("Yes");
		if(i==1) {
		WebElement cate_pos= driver.findElement(By.id("position"));
		cate_pos.sendKeys("1");	
		}
		if(i==2) {
			WebElement cate_pos= driver.findElement(By.id("position"));
			cate_pos.sendKeys("2");	
			}
		if(i==3) {
			WebElement cate_pos= driver.findElement(By.id("position"));
			cate_pos.sendKeys("1");	
			}
		//WebElement createCate= LoginTestAdmin.driver.findElement(By.linkText("Add Category"));
		//createCate.click();
		Select select_des= new Select(driver.findElement(By.id("display_mode")));
		select_des.selectByVisibleText("Products and Description"); ///Products Only, Description Only
		WebElement cate_des1= driver.findElement(By.xpath("//iframe[@id='description_ifr']"));
		cate_des1.sendKeys("Category1");
		WebElement img=driver.findElement(By.xpath("//input[@id='9' and @name='image[image_1]']"));
		img.sendKeys("C:\\Users\\ROOTNEXT\\Pictures\\pic\\"+i+".jpg");
		WebElement logo=driver.findElement(By.xpath("//input[@id='11' and @name='category_icon_path[image_1]']"));
		logo.sendKeys("C:\\Users\\ROOTNEXT\\Pictures\\pic\\"+i+".jpg");
		if(i==1) {
		WebElement radio_button= driver.findElement(By.xpath("//input[@name='parent_id']"));
		radio_button.click();
		}
		if(i==2) {
		WebElement radio_button= driver.findElement(By.xpath("//span[contains(text(),'category one-"+(i-1)+"')]/preceding-sibling::input"));
		radio_button.click();
		}
		if(i==3) {
		WebElement radio_button= driver.findElement(By.xpath("//input[@name='parent_id']"));
		radio_button.click();
		}
		//Select select_att= new Select(driver.findElement(By.xpath("//select[@name='attributes']")));
		//select_att.selectByVisibleText("Price");
		


		WebElement save_Att1= driver.findElement(By.xpath("//button[normalize-space()='Save Category']"));
		save_Att1.submit();
		String expectedUrl = driver.getCurrentUrl();
		//Assert.assertTrue(expectedUrl.equals(URL));
	//WebElement error_msg = driver.findElement(By.xpath("//span[contains(text(),'The slug has already been taken.')]"));
	if(!expectedUrl.equals(URL)) {
		WebElement img1=driver.findElement(By.xpath("//input[@id='9' and @name='image[image_1]']"));
		img1.sendKeys("C:\\Users\\BJIT\\Pictures\\1.jpg");
		WebElement logo2=driver.findElement(By.xpath("//input[@id='11' and @name='category_icon_path[image_1]']"));
		logo2.sendKeys("C:\\Users\\BJIT\\Pictures\\2.jpg");
			WebElement unique_slug= driver.findElement(By.id("slug"));
			String slug = "slug-" + new Random().nextInt(1000);
			unique_slug.sendKeys(slug);

			WebElement save_Att2= driver.findElement(By.xpath("//button[normalize-space()='Save Category']"));
			save_Att2.submit();	}
	}



	  }
	
	
}
