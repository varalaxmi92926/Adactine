package excel;


	import java.io.FileOutputStream;
	import java.io.IOException;
	import java.util.Scanner;

	import org.apache.poi.xssf.usermodel.XSSFRow;
	import org.apache.poi.xssf.usermodel.XSSFSheet;
	import org.apache.poi.xssf.usermodel.XSSFWorkbook;

	public class ExcelWriting  {

		public static void main(String[] args) throws IOException {
			
			
			//it convert into writing mode
			FileOutputStream fo = new FileOutputStream("C:\\Users\\Admin\\eclipse-workspace\\EMS-Project\\documentEMS\\Writting-data.xlsx");
			XSSFWorkbook wb = new XSSFWorkbook();
			XSSFSheet sheet = wb.createSheet();
			Scanner sc = new Scanner(System.in);
			for(int r=0; r< 3;r++) {
				//create row
				 XSSFRow row = sheet.createRow(r);
				 for(int c=0;c< 3;c++) {
					 System.out.println("Enter value");
					 String value=sc.next();
					 row.createCell(c).setCellValue(value);
					 
				 }
			}
			
			wb.write(fo);
			wb.close();
			fo.close();
			System.out.println("Writing is Done!");

		}

	}


