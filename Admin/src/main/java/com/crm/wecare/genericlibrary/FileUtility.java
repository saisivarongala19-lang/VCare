package com.crm.wecare.genericlibrary;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FileUtility {

    private final String propertyPath = "./src/test/resources/CommonData.properties";
    private final String excelPath = "./src/test/resources/TestData.xlsx";

    public String readDataFromPropertyFile(String key) throws IOException {
        FileInputStream fis = new FileInputStream(propertyPath);
        Properties p = new Properties();
        p.load(fis);
        return p.getProperty(key);
    }

    public String readStringDataFromExcelFile(String sheet, int row, int cell) throws IOException {
        FileInputStream fis = new FileInputStream(excelPath);
        Workbook wb = WorkbookFactory.create(fis);
        return wb.getSheet(sheet).getRow(row).getCell(cell).getStringCellValue();
    }
}
