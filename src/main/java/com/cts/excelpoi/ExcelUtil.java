package com.cts.excelpoi;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import java.io.FileInputStream;
import java.io.IOException;

public class ExcelUtil {
    public static void readExcelData(String testcaseName){
        try(FileInputStream fis= new FileInputStream("testdata/purchaseapp.testdata.xlsx")){
            Workbook wb= WorkbookFactory.create(fis);
            Sheet s = wb.getSheetAt(0);
            int rowCount = s.getPhysicalNumberOfRows();
            for(int eachRow=1;eachRow<rowCount;eachRow++){
                Row r=s.getRow(eachRow);
                int cellCount= r.getPhysicalNumberOfCells();
                String tcn = r.getCell(2).getStringCellValue().trim().replaceAll(" ","").toLowerCase();
                String tcrunstring = r.getCell(3).getStringCellValue().trim().replaceAll(" ","").toLowerCase();
                if(tcn.equalsIgnoreCase(testcaseName.toLowerCase()) && tcrunstring.equalsIgnoreCase("y")){

                    for(int eachCell=4;eachCell<cellCount;eachCell++){
                        String celldata=r.getCell(eachCell).getStringCellValue();
                        System.out.println(celldata+"\t");
                    }
                    System.out.println();
                }

            }

        }catch(IOException ioe){

        }

    }
    public static void main(String... abcdef){
        ExcelUtil.readExcelData("verifyhomepagetitle43");
    }
}
