package com.advancepackage;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;


public class Handlingcalenderpopups {

	@Test
	public void irctcTest() {
		ChromeOptions opt=new ChromeOptions();
		opt.addArguments("--disable-notifications");
		WebDriver driver=new ChromeDriver(opt);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.irctc.co.in/nget/train-search");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//span[@class='ng-tns-c58-10 ui-calendar']")).click();
		driver.findElement(By.xpath("//a[.='30']")).click();
		
	}
	
	@Test
	public void goIbibo() {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.goibibo.com/");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//span[@role='presentation']")).click();
		driver.findElement(By.xpath("(//span[text()='Departure'])[1]")).click();
		for(;;) {
			try {
		driver.findElement(By.xpath("//div[text()='September 2025']/ancestor::div[@class='DayPicker-Month']/descendant::p[text()='23']")).click();
		break;
		}catch(Exception e) {
		driver.findElement(By.xpath("//span[@aria-label='Next Month']")).click();
		
	   }
		}
	}
			
			@Test
			public void redbusTest() {
				WebDriver driver=new ChromeDriver();
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
				driver.get("https://www.redbus.in/");
				driver.manage().window().maximize();
				driver.findElement(By.xpath("//span[@class='doj___e69938']")).click();
			for(;;) {
				try {
			
		       driver.findElement(By.xpath("//span[text()='15 Jul, 2025']")).click();   // //p[text()='July'and'2025']/ancestor::div[@class='monthYearHolidayWrap___69b3f0']
		       break;
				}catch(Exception e) {
		       driver.findElement(By.xpath("//i[@class='icon icon-arrow arrow___2dd861 right___841620 ']")).click();
				
				}
			}
	}
			
			@Test
			public void makemyTripTest() {
				WebDriver driver=new ChromeDriver();
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
				driver.get("https://www.makemytrip.com/");
				driver.manage().window().maximize();
				driver.findElement(By.xpath("//span[@class='commonModal__close']")).click();
				driver.findElement(By.xpath("(//p[@class='blackText font20 code lineHeight36'])[1]")).click();
				for(;;) {
					try {
				
				driver.findElement(By.xpath("//div[text()='August 2025']/ancestor::div[@class='DayPicker-Month']/descendant::p[text()='2']")).click();
					break;
					}catch(Exception e) {
				driver.findElement(By.xpath("//span[@aria-label='Next Month']")).click();
				
					}
				
				
			}
		
}
			
			@Test
			public void ksrtcTest() {
				WebDriver driver=new ChromeDriver();
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
				driver.get("https://www.airindia.com/");
				driver.manage().window().maximize();
				driver.findElement(By.name("dpFrom")).click();
				
			}
			
			
			
			
			
			
			
			
			
			
			
			
			
			
}