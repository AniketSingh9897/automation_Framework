package com.utility;

import com.ui.pojo.User;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;

public class ExcelReaderUtility {

    public static Iterator<User> readExcelFile(String fileName) {
        List<User> userList = new ArrayList<>();
        File file = new File(System.getProperty("user.dir") + "//testData//" + fileName);
        try (FileInputStream fis = new FileInputStream(file);
             XSSFWorkbook workbook = new XSSFWorkbook(fis)) {
            XSSFSheet sheet = workbook.getSheet("Sheet1");
            Iterator<Row> rowIterator = sheet.iterator();
            if (rowIterator.hasNext()) {
                rowIterator.next(); // skip header row
            }
            while (rowIterator.hasNext()) {
                Row row = rowIterator.next();
                Cell emailCell = row.getCell(0);
                Cell passwordCell = row.getCell(1);
                String email = (emailCell != null) ? emailCell.toString().trim() : "";
                String password = (passwordCell != null) ? passwordCell.toString().trim() : "";
                userList.add(new User(email, password));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return userList.iterator();
    }

}
