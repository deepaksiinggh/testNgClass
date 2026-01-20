package ddt;
import java.io.FileInputStream;
import java.io.IOException;
import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;


public class ReadDataFromExcel {

	
	
@Test
public void single() throws EncryptedDocumentException, IOException {
	FileInputStream fis = new FileInputStream("D:\\Qspider\\dataToExcel.xlsx");
	Workbook wb = WorkbookFactory.create(fis);
	Sheet sheet  =wb.getSheet("Sheet1");
	String userName = sheet.getRow(1).getCell(0).toString();
	System.out.println(userName);
	String password = sheet.getRow(1).getCell(1).toString();
	System.out.println(password);
	
}




@Test
public void multipleData() throws EncryptedDocumentException, IOException {
	FileInputStream fis = new FileInputStream("D:\\Qspider\\dataToExcel.xlsx");
	Workbook wb = WorkbookFactory.create(fis);
	Sheet sheet  =wb.getSheet("Sheet1");
	int row = sheet.getPhysicalNumberOfRows();
	int column = sheet.getRow(0).getPhysicalNumberOfCells();
	
	String[][] str = new String[row][column];
	for(int i=0;i<row;i++) {
		for(int j=0;j<column;j++) {
			str[i][j]= sheet.getRow(i).getCell(j).toString();
		}
	}
	

	
	for(int i=0;i<row;i++) {
		for(int j=0;j<column;j++) {
			System.out.println(str[i][j]+" ");
		}
		System.out.println(" ");	
	
	}
	
	
	
	
	
}
	
}
