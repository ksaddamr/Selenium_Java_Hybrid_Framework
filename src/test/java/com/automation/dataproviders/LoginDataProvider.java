
package com.automation.dataproviders;

import org.testng.annotations.DataProvider;
import com.automation.utilities.ExcelUtils;

public class LoginDataProvider {

//	@DataProvider(name = "loginData")
//	public static Object[][] getLoginData() throws Exception {
//	    return ExcelUtils.getExcelData();
//	}
	
	
	@DataProvider(name = "loginData")
	public static Object[][] getLoginData() throws Exception {

	    Object[][] data = ExcelUtils.getExcelData();

	    System.out.println("DataProvider called");
	    System.out.println("Rows received: " + data.length);
	    System.out.println("Columns received: " + data[0].length);

	    return data;
	}
}
