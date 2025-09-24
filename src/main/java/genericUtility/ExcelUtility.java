package genericUtility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility 
{
	/**
	 * This is generic method to fetch single cell data from excel file 
	 * @param sheetName
	 * @param rowIndex
	 * @param cellIndex
	 * @return
	 * @throws Exception
	 */
	public String getSingleDataFromExcelFile(String sheetName,int rowIndex, int cellIndex) throws Exception
	{
		FileInputStream fis=new FileInputStream(IPathUtility.vtigerExcelPath);
		Workbook wb= WorkbookFactory.create(fis);
		Cell cell=wb.getSheet(sheetName).getRow(rowIndex).getCell(cellIndex);
		DataFormatter df=new DataFormatter();
		String value=df.formatCellValue(cell);
		return value;

	}
	public List<String>getMultipleDataFromExcelFile(String sheetName,int rowStartIndex,int cellStartIndex)throws Exception
	{
		FileInputStream fis=new FileInputStream(IPathUtility.vtigerExcelPath);
		Workbook wb=WorkbookFactory.create(fis);
		Sheet sh=wb.getSheet(sheetName);
		DataFormatter df=new DataFormatter();
		List<String>al=new ArrayList<String>();
		for(int i=rowStartIndex;i<=sh.getLastRowNum();i++)
		{
			Row r=sh.getRow(i);
			for(int j=cellStartIndex;j<r.getLastCellNum();j++)
			{
				Cell cell=r.getCell(j);
				al.add(df.formatCellValue(cell));
			}
		}
		return al;
	}

	public void writeDataToExcelFile(String sheetName, int rowIndex, int cellIndex,String value)throws Exception
	{
		FileInputStream fis=new FileInputStream(IPathUtility.excelPath);
		Workbook wb=WorkbookFactory.create(fis);
		Sheet sh;
		try {
			sh=wb.getSheet(sheetName);

		}catch(NullPointerException e)
		{
			sh=wb.createSheet(sheetName);
		}
		Row r;
		try {
			r=sh.getRow(rowIndex);
		}catch(NullPointerException e)
		{
			r=sh.createRow(rowIndex);
		}
		Cell cell=r.createCell(cellIndex);
		cell.setCellValue(value);
		FileOutputStream fos=new FileOutputStream(IPathUtility.excelPath);
		wb.write(fos);
	}

}