package com.advancepackage;

import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;



public class fetchTheProductTextandprice {
@Test
public void getValue() throws IOException {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.flipkart.com/");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	driver.findElement(By.xpath("//input[@type='text']")).sendKeys("Iphone 15");
	driver.findElement(By.xpath("//button[@type='submit']")).click();
	List<WebElement> ipne = driver.findElements(By.xpath("//div[@class='KzDlHZ']"));
	List<WebElement> price = driver.findElements(By.xpath("//div[@class='Nx9bqj _4b5DiR']"));
	int count = ipne.size();
	
	System.out.println(count);
	XSSFWorkbook book=new XSSFWorkbook(); //create a new spreadsheet
	XSSFSheet sheet = book.createSheet("sheetofprice");
	for(int i=0;i<count;i++) {
		WebElement iphone = ipne.get(i);
		String text=iphone.getText();
		WebElement priceele = price.get(i);
		String text2 = priceele.getText();
		XSSFRow row = sheet.createRow(i);
		XSSFCell cell1 = row.createCell(0);
		XSSFCell ceel2 = row.createCell(1);
		
		cell1.setCellValue(text);
		ceel2.setCellValue(text2);
	}
	
		FileOutputStream fos=new FileOutputStream("./excelsht/Book1.xlsx");
		book.write(fos);
		book.close();
		
	}
	
	
}


