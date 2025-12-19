package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {
	
	@DataProvider(name="LoginData")
	public String[][]getData() throws IOException{
		//taking excel file from testdata
		String path=".\\test Data\\logindata.xlsx";
		
		Excel_util ex=new Excel_util(path);
		
		int totalrows=ex.getRowCount("sheet1");
		int totalcell=ex.getCellCount("sheet1", 1);
		
		String logindata[][]=new String[totalrows][totalcell];
		
		for(int i=1;i<=totalrows;i++) {
			for(int j=0;j<totalcell;j++) {
				logindata[i-1][j]=ex.getCellData("sheet1", i, j);
			}
		}
		return logindata; //returning 2 dimensional array
	}
}
