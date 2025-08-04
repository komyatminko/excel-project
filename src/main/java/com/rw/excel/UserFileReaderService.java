package com.rw.excel;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import com.rw.excel.models.User;

@Service
public class UserFileReaderService {

	public List<String[]> readAllRows() {
        List<String[]> rows = new ArrayList<>();
        List<User> users = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(getClass().getResourceAsStream("/data.txt")))) {

            String line;
            String[] parts = null;
            boolean firstLine = true;
            
            while ((line = reader.readLine()) != null) {
               if(firstLine) {
            	   firstLine = false;
            	   continue;
            	   
               }else {
            	   parts = line.split("\\|");
            	   int id = Integer.parseInt(parts[0]);
            	   String name = parts[1];
            	   int age = Integer.parseInt(parts[2]);
            	   users.add(new User(id, name, age));
               }
               
                
                rows.add(parts);
            }
            
            writeDataToExcel(users);
            users.forEach(user->  System.out.println("User " + user.getName()));
           

        } catch (Exception e) {
            e.printStackTrace();
        }

        return rows;
    }
	

	public void writeDataToExcel(List<User> users) throws IOException {
	    Workbook workbook = new XSSFWorkbook();

	    Sheet sheet = workbook.createSheet("Users");
	    sheet.setColumnWidth(0, 6000);
	    sheet.setColumnWidth(1, 6000);
	    sheet.setColumnWidth(2, 4000);

	    // Header row
	    Row headerRow = sheet.createRow(0);
	    Cell headerCell = headerRow.createCell(0);
	    headerCell.setCellValue("Id");

	    headerCell = headerRow.createCell(1);
	    headerCell.setCellValue("Name");

	    headerCell = headerRow.createCell(2);
	    headerCell.setCellValue("Age");

	    // Data rows
	    int rowIndex = 1;
	    for (User user : users) {
	        Row row = sheet.createRow(rowIndex++);

	        Cell cell = row.createCell(0);
	        cell.setCellValue(user.getId());

	        cell = row.createCell(1);
	        cell.setCellValue(user.getName());

	        cell = row.createCell(2);
	        cell.setCellValue(user.getAge());
	    }

	    File currDir = new File("C:/Users/myatminko/workspace/Excel Output");
	    String path = currDir.getAbsolutePath();
	    String fileLocation = path + File.separator + "users.xlsx";

	    try (FileOutputStream outputStream = new FileOutputStream(fileLocation)) {
	        workbook.write(outputStream);
	    }
	    workbook.close();

	    System.out.println("Excel file saved");
	}

}
