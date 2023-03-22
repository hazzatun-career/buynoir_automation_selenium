package product_adding.productTypes;

import java.time.LocalDate;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import sell_pro_auth.login_admin;
import sell_pro_auth.reg_admin;


public class simpleType {

	public static void main(String[] args) {
		String incs=reg_admin.inc_s;

		
		
		login_admin.main(args);
		WebDriver driver=login_admin.driver;
		
		
			driver.get("https://buynoirtest"+incs+".buynoir.co/admin/configuration/catalog/products");
			WebElement add_file_size= driver.findElement(By.xpath("//label[normalize-space()='Allowed File Upload Size (in Kb)']/following-sibling::input"));
			WebElement add_im_size= driver.findElement(By.xpath("//label[normalize-space()='Allowed Image Upload Size (in Kb)']/following-sibling::input"));
			if(add_im_size.getAttribute("value").isEmpty()|| add_file_size.getAttribute("value").isEmpty()) {
			WebElement openAtt= driver.findElement(By.xpath("//div[contains(text(),'Attribute')]"));
			openAtt.click();
			
			add_im_size.sendKeys("50000");
			
			add_file_size.sendKeys("50000");
			WebElement save_img_size = driver.findElement(By.xpath("//button[normalize-space()='Save']"));
			save_img_size.submit();
			}
			
			else {		
		for(int i=1; i<9; i++) {
			
			driver.get("https://buynoirtest"+incs+".buynoir.co/admin/catalog/products");
			String slug = "simple"+i+new Random().nextInt(1000);
		
			
		WebElement createProduct= driver.findElement(By.linkText("Add Product"));
		createProduct.click();
		
		Select pro_type = new Select(driver.findElement(By.id("type")));
		pro_type.selectByVisibleText("Simple");
		//attribute family
		Select pro_attamily = new Select(driver.findElement(By.id("attribute_family_id")));
		pro_attamily.selectByVisibleText("Default");//use also different attribute families
		//attribute family end
		WebElement simple_sku= driver.findElement(By.xpath("//input[@id='sku']"));
		simple_sku.sendKeys("simple"+i);
		
		WebElement simple_form= driver.findElement(By.xpath("//button[normalize-space()='Next']"));
		simple_form.submit();
		String expectedUrl = driver.getCurrentUrl();

	if(expectedUrl.equals("https://buynoirtest"+incs+".buynoir.co/admin/catalog/products/create")) {
		WebElement simple_sku1= driver.findElement(By.xpath("//input[@id='sku']"));			
			simple_sku1.sendKeys(slug);
			WebElement simple_form1= driver.findElement(By.xpath("//button[normalize-space()='Next']"));
			simple_form1.submit();

				WebElement simple_name= driver.findElement(By.xpath("//input[@id='name']"));
				simple_name.sendKeys("simple"+i);
				//Select simple_taxcat = new Select(driver.findElement(By.id("tax_category_id")));
				//simple_taxcat.selectByVisibleText("taxcat1");
				
				WebElement url_key= driver.findElement(By.xpath("//label[normalize-space()='URL Key']/following-sibling::input[@id='url_key']"));
				url_key.sendKeys(slug);
			
			
	}
		

		
		//simpleForm
	else {

		WebElement simple_name= driver.findElement(By.xpath("//input[@id='name']"));
		simple_name.sendKeys("simple"+i);
		//Select simple_taxcat = new Select(driver.findElement(By.id("tax_category_id")));
		//simple_taxcat.selectByVisibleText("taxcat1");
	}		
		//simpleForm end
		
		if(i!=1) {
		//simple1-new off
		WebElement simple_new = driver.findElement(By.xpath("(//span[@class='slider round'])[1]"));
		simple_new.click();
		//simple1-new off end
		}
		
		if(i!=3) {
		//simple2-featured off
		WebElement simple_featured = driver.findElement(By.xpath("(//span[@class='slider round'])[2]"));
		simple_featured.click();
		//simple2-featured off end
		}
		if(i!=4) {
		// simple3-visible individually off
		WebElement simple_visi = driver.findElement(By.xpath("(//span[@class='slider round'])[3]"));
		simple_visi.click();
		// simple3-visible individually off end
		}
		if(i!=5) {
		//simple4-status off
		WebElement simple_status = driver.findElement(By.xpath("(//span[@class='slider round'])[4]"));
		simple_status.click();
		//simple4-status off end
		}
		Select pro_color = new Select(driver.findElement(By.id("color")));
		pro_color.selectByVisibleText("Red");//2671-2675
		Select pro_size = new Select(driver.findElement(By.id("size")));
		pro_size.selectByVisibleText("S");//2676-2679
		//Select pro_brand = new Select(LoginTestAdmin.driver.findElement(By.id("brand")));
		//pro_brand.selectByVisibleText("267"+i);
		
		if(i!=6) {
		//simple5-Guest checkout off
		WebElement simple_guest = driver.findElement(By.xpath("(//span[@class='slider round'])[5]"));
		simple_guest.click();
		//simple5-Guest checkout off end
		//8-14-22
		}
		WebElement simple_desOpen = driver.findElement(By.xpath("//div[contains(text(),'Description')]"));
		simple_desOpen.click();
		
		WebElement simple_sdes = driver.findElement(By.xpath("//iframe[@id='short_description_ifr']"));
		simple_sdes.sendKeys("short des");
		WebElement simple_des = driver.findElement(By.xpath("//iframe[@id='description_ifr']"));
		simple_des.sendKeys("Des");
		WebElement simple_medes = driver.findElement(By.xpath("//div[contains(text(),'Meta Description')]"));
		simple_medes.click();
		WebElement simple_meta = driver.findElement(By.xpath("//textarea[@id='meta_title']"));
		simple_meta.sendKeys("Meta Title");		
		WebElement simple_mkeys = driver.findElement(By.xpath("//textarea[@id='meta_keywords']"));
		simple_mkeys.sendKeys("Meta Keywords");		
		WebElement simple_mdes = driver.findElement(By.xpath("//textarea[@id='meta_description']"));
		simple_mdes.sendKeys("Meta description");
		WebElement simple_hprice = driver.findElement(By.xpath("//div[contains(text(),'Price')]"));
		simple_hprice.click();
		WebElement simple_price = driver.findElement(By.xpath("//input[@id='price']"));
		simple_price.sendKeys("300");
		WebElement simple_buyCost = driver.findElement(By.xpath("//input[@id='cost']"));
		simple_buyCost.sendKeys("250");
		//simple8-special price
		if(i==7) {
		LocalDate date_tday=java.time.LocalDate.now();
		LocalDate futureDate = LocalDate.now().plusMonths(1);
		String dtday=date_tday.toString();
		String ftday=futureDate.toString();
		
		WebElement simple_special = driver.findElement(By.xpath("//input[@id='special_price']"));
		simple_special.sendKeys("270");
		WebElement simple_spriceFrom = driver.findElement(By.xpath("//input[@name='special_price_from']"));
		simple_spriceFrom.sendKeys(dtday);
		WebElement simple_spriceTo = driver.findElement(By.xpath("//input[@name='special_price_to']"));
		simple_spriceTo.sendKeys(ftday);
		}
		//simple8-special price end
		
		
		
		WebElement simple_hship = driver.findElement(By.xpath("//div[contains(text(),'Shipping')]"));
		simple_hship.click();
		WebElement simple_proWeight = driver.findElement(By.xpath("//input[@id='weight']"));
		simple_proWeight.sendKeys("5");

		if(i!=8) {
		//simple6-inventories no
		WebElement simple_inven = driver.findElement(By.xpath("//div[contains(text(),'Inventories')]"));
		simple_inven.click();
		////input[@type='text']/preceding-sibling::
		WebElement simple_inv1= driver.findElement(By.xpath("//label[contains(text(),'Default')]/following-sibling::input[@type='text']"));
		simple_inv1.sendKeys("10");	
		//WebElement simple_inv2= driver.findElement(By.xpath("//input[@name='inventories[296]']"));
		//simple_inv2.sendKeys("20");			
		//simple6-inventories no end
		}
		
		//image add
		WebElement simple_images = driver.findElement(By.xpath("//div[contains(text(),'Images')]"));
		simple_images.click();
		WebElement simple_img= driver.findElement(By.xpath("//label[normalize-space()='Add Image']"));
		simple_img.click();
		WebElement simple_img_up= driver.findElement(By.xpath("//input[@name='images[]']"));
		simple_img_up.sendKeys("C:\\Users\\ROOTNEXT\\Pictures\\pic\\"+i+".jpg");	
		//image add end
		
		WebElement simple_cate = driver.findElement(By.xpath("//div[contains(text(),'Categories')]"));
		simple_cate.click();

		 if(i==1) {
		WebElement simple_cateSelect2 = driver.findElement(By.xpath("//span[contains(text(),'Root')]/preceding-sibling::input[@type='checkbox']"));
		simple_cateSelect2.click();
	}
		 else if(i>1 && i<5) {
		WebElement simple_cateSelect1 = driver.findElement(By.xpath("//span[contains(text(),'category one-"+(i-1)+"')]/preceding-sibling::input[@type='checkbox']"));
		simple_cateSelect1.click();
		}

		 else {
			WebElement simple_cateSelect3 = driver.findElement(By.xpath("//span[contains(text(),'category one-3')]/preceding-sibling::input[@type='checkbox']"));
			simple_cateSelect3.click();
	}
	 
//		//simple7-all on		
//		//simple7-all on end
//		if(i==2) {
//		WebElement simple_linkedPro = driver.findElement(By.xpath("//div[contains(text(),'Linked Products')]"));
//		simple_linkedPro.click();
//		
//		WebElement simple_upsell = driver.findElement(By.xpath("(//div[@class='control-group']//input[@placeholder='Start typing product name'])[1]"));
//		simple_upsell.sendKeys("simple1");
//		WebElement simple_upsell1 = simple_upsell.findElement(By.xpath("//li[normalize-space()='simple1']"));
//		simple_upsell1.click();
//		
//		WebElement simple_crosssell = driver.findElement(By.xpath("(//div[@class='control-group']//input[@placeholder='Start typing product name'])[2]"));
//		simple_crosssell.sendKeys("simple1");
//		WebElement simple_csell1 = simple_crosssell.findElement(By.xpath("//li[normalize-space()='simple1']"));
//		simple_csell1.click();
//		
//		WebElement simple_related = driver.findElement(By.xpath("(//div[@class='control-group']//input[@placeholder='Start typing product name'])[3]"));
//		simple_related.sendKeys("simple1");
//		WebElement simple_rsell1 = simple_related.findElement(By.xpath("//li[normalize-space()='simple1']"));
//		simple_rsell1.click();
//		
//		}
		
		WebElement simple_save = driver.findElement(By.xpath("//button[normalize-space()='Save & Finish']"));
		simple_save.submit();

		}
		driver.close();
			}
	}

}
