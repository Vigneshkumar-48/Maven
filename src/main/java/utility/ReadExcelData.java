package utility;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;

public class ReadExcelData {
    public static String getParticularData(int rowno, int colno){
        String data = null;

        try{
            File file = new File("C:\\Users\\vigne\\Downloads\\DataDriven_IPT (1).xlsx");
            Workbook book = new XSSFWorkbook(file);

            Sheet sheet = book.getSheet("Sheet1");
            Row row = sheet.getRow(rowno);
            Cell cell = row.getCell(colno);

            int lastRowno = sheet.getLastRowNum();
            System.out.println("No of rows: " + lastRowno);

            short lastCellNum= sheet.getRow(0).getLastCellNum();
            System.out.println("No of columns: " + lastCellNum);

                    DataFormatter format = new DataFormatter();
                    data = format.formatCellValue(cell);
                    System.out.println(data);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return data;




    }

}
