package com.advancepackage;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.time.Duration;
import java.util.List;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Brokenlinkss {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

	WebDriver d=new ChromeDriver();
	d.get("https://retail.onlinesbi.sbi/");
	d.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	d.manage().window().maximize();
	List<WebElement> allLinks = d.findElements(By.xpath("//a"));
	System.out.println(allLinks.size());
	for(WebElement eachlink:allLinks)
	{
		String link = eachlink.getAttribute("href");
		 try {
			 URL url=new URL(link);
				HttpURLConnection httpconn = (HttpURLConnection)url.openConnection();
				int statuscode = httpconn.getResponseCode();
				if(statuscode>=400) {
					System.out.println(link+"==>"+statuscode);
				}
			 	
		} catch (Exception e) {
			// TODO: handle exception
		}	
			
	}
	d.quit();
	}
	
	@Test
	public void test1() {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		List<WebElement> ele = driver.findElements(By.xpath("//a"));
		System.out.println(ele.size());
		for(WebElement eachlink:ele) {
			String links = eachlink.getAttribute("href");
			try {
				URL url=new URL(links);
				HttpURLConnection httpconn = (HttpURLConnection)url.openConnection();
				int statuscode = httpconn.getResponseCode();
				if(statuscode>=400) {
					System.out.println(links+"===>"+statuscode);
				}
				
			}catch(Exception e) {
				System.out.println("no more broken links");
			}
		}
		driver.quit();
	}

	@Test
	public void test2() {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		List<WebElement> eles = driver.findElements(By.xpath("//a"));
		for(WebElement link:eles) {
			String url = link.getAttribute("href");
			if(url==null||url.isEmpty())
			{
				System.out.println("url is empty");
			continue;
			}
			try {
				HttpURLConnection connec = (HttpURLConnection)URI.create(url).toURL().openConnection();
				connec.setRequestMethod("HEAD");
				connec.connect();
				int statuscode = connec.getResponseCode();
				if(statuscode>=400) {
				System.out.println(url+"is a brokenlink"+statuscode);
				}
//				else {
//					System.out.println(url+"is a valid link"+statuscode);
//				} 
	}
			
			
				catch(Exception e) {
					System.out.println(e.getMessage());
				}
			}
		driver.quit();
		
	
	
	
	
	
	
	
	
	
	}
}
