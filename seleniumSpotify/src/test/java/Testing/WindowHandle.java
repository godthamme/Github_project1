package Testing;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver.Timeouts;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class WindowHandle
{
	@Test
	public void test()
	
	{
		WebDriver driver = new ChromeDriver();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		 driver.manage().window().maximize();
		 driver.get("https://demowebshop.tricentis.com/");
		 String parent = driver.getWindowHandle();
		 driver.findElement(By.linkText("Register")).click();
		 driver.switchTo().window(parent);
		 System.out.println("parent window handled");
		 driver.close();
	}
}
