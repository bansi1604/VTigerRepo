package Practice;

import java.io.FileInputStream;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import genericUtility.ExcelUtility;

public class FatchingDataFromExcelFile {

	public static void main(String[] args) throws Exception {
		FileInputStream fis=new FileInputStream("C:\\Users\\Bansi\\Desktop\\TestData.xlsx");
		//XSSFWorkbook wb=new XSSFWorkbook(fis);
		//XSSFSheet sh=wb.getSheet("Animal");
		//XSSFRow r=sh.getRow(1);
		//XSSFCell cell=r.getCell(1);
		//String value=cell.getStringCellValue();
		//System.out.println(value);
		
		//String value=new XSSFWorkbook(fis).getSheet("Animal").getRow(1).getCell(1).getStringCellValue();
		//System.out.println(value);
		
		ExcelUtility eUtil=new ExcelUtility();
		String value=eUtil.getSingleDataFromExcelFile("Animal", 1, 3);
		System.out.println(value);
		
		//String value1=eUtil.getDataFromExcelFile("Fish", 1, 3);
		//System.out.println(value1);
	}
	
	

}
