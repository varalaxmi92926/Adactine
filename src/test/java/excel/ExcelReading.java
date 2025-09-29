package excel;


	import java.io.FileInputStream;
	import java.io.IOException;

	import org.apache.poi.xssf.usermodel.XSSFRow;
	import org.apache.poi.xssf.usermodel.XSSFSheet;
	import org.apache.poi.xssf.usermodel.XSSFWorkbook;

	public class ExcelReading {
		public static void main(String[] args) throws IOException {
			
			//it will convert to reading mode
			FileInputStream fs = new FileInputStream("C:\\Users\\Admin\\eclipse-workspace\\EMS-Project\\documentEMS\\BOOK2.xlsx");
			XSSFWorkbook wb = new XSSFWorkbook(fs);
			XSSFSheet sheet = wb.getSheet("Sheet1");
			
			//identify the rows&cell
			int rows =sheet.getLastRowNum();
			int cell = sheet.getRow(rows).getLastCellNum();
			
			for(int i=0; i<= rows;i++) {
				XSSFRow row = sheet.getRow(i);
				for(int c=0;c< cell;c++) {
					String value = row.getCell(c).toString();
					System.out.print(value + "  ");
				}
				System.out.println();
				
			}
			
			
		}

	}


