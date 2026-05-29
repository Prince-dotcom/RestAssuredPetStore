package api.utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {

	@DataProvider(name="Data")
	public String[][] getalldata() throws IOException{
		
		String path=System.getProperty("user.dir")+"//testdata//userdata.xlsx";	
		xlUtility xl=new xlUtility(path);
		
		int row=xl.getRowCount("Sheet1");
		int col=xl.getCellCount("Sheet1",1);
		
		String[][] data=new String[row][col];
		
		for(int i=1;i<=row;i++) {
			for(int j=0;j<col;j++) {
				data[i-1][j]=xl.getCellData("Sheet1",i, j);			
			}
		}
		
		return data;			
	}
	
	@DataProvider(name="Usernames")
	public String[] getusername() throws IOException{
		
		String path=System.getProperty("user.dir")+"//testdata//userdata.xlsx";	
		xlUtility xl=new xlUtility(path);
		
		int row=xl.getRowCount("Sheet1");
		
		String data[]=new String[row];
		
		for(int i=1;i<=row;i++) {
				data[i-1]=xl.getCellData("Sheet1",i,1);			
			}		
		return data;			
	}
}
