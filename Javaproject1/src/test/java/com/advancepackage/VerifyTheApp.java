package com.advancepackage;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;
import io.github.bonigarcia.wdm.WebDriverManager;

public class VerifyTheApp   {
	
 
	
@Test
public void verifyAppTest() {
	WebDriverManager.chromedriver().setup();
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.josalukkaseasybuy.com");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	driver.findElement(By.xpath("//span[.='About']")).click();
	driver.findElement(By.xpath("//span[.='Scheme Registration']")).click();
	WebElement ele = driver.findElement(By.xpath("(//img[@class='gl-w-100 gl-h-100 gl-m-auto'])[2]"));
	WebElement ele2 = driver.findElement(By.xpath("(//div[.='Start Now'])[1]"));
	ele.isDisplayed();
	ele2.isDisplayed();
	System.out.println("image is displayed");
	System.out.println("text is displayed");
	
}
@Test
public void verifyApTest() throws InterruptedException {
	WebDriverManager.chromedriver().setup();
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.manyavar.com");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	List<WebElement> allele = driver.findElements(By.xpath("//div[@class='content-asset']"));
	int count=allele.size();
	System.out.println(count);
	Thread.sleep(2000);
	Actions act=new Actions(driver);
	WebElement men = driver.findElement(By.id("men"));
	
	act.moveToElement(men);
	//String s=men.getText();
	driver.quit();
	
}
}
