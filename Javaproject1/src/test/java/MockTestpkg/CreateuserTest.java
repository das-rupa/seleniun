package MockTestpkg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CreateuserTest {

	@Test
	public void Createuserr() {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("http://automationexercise.com");
		WebElement homelogo = driver.findElement(By.xpath("//img[@alt='Website for practice automation']"));
		Assert.assertEquals(homelogo,"Home");
		System.out.println("home page is visibles");
	}
}
