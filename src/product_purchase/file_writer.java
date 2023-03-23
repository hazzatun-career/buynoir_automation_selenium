package product_purchase;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class file_writer {

	public static void main(String[] args) {
		try (FileWriter fw = new FileWriter("C:\\selenium_webdriver\\email_list.txt", true);
				 BufferedWriter bw = new BufferedWriter(fw)) {

				bw.write("");
				
				bw.newLine();   // add new line, System.lineSeparator()

		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}   

	}

}
