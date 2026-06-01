package com.utility;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;

public class ReadExcelDate {

    public static void getAllData(){
        try {
            File file = new File("C:\\Users\\muthu\\Sheet1.xlsx");
            Workbook book = new XSSFWorkbook(file);
            Sheet sheet = book.getSheet("Sheet1");

            int lastRowNum = sheet.getLastRowNum();
            System.out.println("No of row:"+lastRowNum);

            short lastColumnNum = sheet.getRow(0).getLastCellNum();
            System.out.println("No of column:"+lastColumnNum);

            for (int rows=0;rows<=lastRowNum;rows++){
                Row row = sheet.getRow(rows);

                for (int columns=0;columns<=lastColumnNum;columns++){
                    Cell cell = row.getCell(columns);
                    DataFormatter dataFormat = new DataFormatter();
                    String data = dataFormat.formatCellValue(cell);
                    System.out.println(data);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        }
        public static void main(String[] args){
        getAllData();
        }
    }