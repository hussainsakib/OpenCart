package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;



public class DataProviders {
	
	@DataProvider(name="loginData")
	public String[][] loginData() throws IOException{
		
		String path=".\\testData\\OpenCart_login.xlsx";
		
		ExcelUtility xlUtils = new ExcelUtility(path);
		
	    int totalRow = xlUtils.getRowCount("Sheet1");
	    int totalCell = xlUtils.GetCellCount("Sheet1", 1);
		
		String loginData[][]=new String[totalRow][totalCell];
		
		for(int i=1;i<=totalRow;i++) {
			
			for(int j=0;j<totalCell;j++) {
				
				loginData[i-1][j]=xlUtils.GetCellData("Sheet1", i, j);
				
			}
		}
		
		return loginData;
		
	}

}
