package Data;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;

public class DataReader {

	public void getJsonDataToMap() throws IOException {
		// read json to string 
		String Json =  FileUtils.readFileToString(new File("C:\\Users\\Chary\\eclipse-workspace\\SeleniumFramework\\src\\test\\java\\Data\\PurchaseOrder.json"));
	
	   // string to Map convert 
		
	
	
	}
}
