package Hardcoding;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;


public class Spotifylogin
{
	public static void main(String[] args) throws Exception 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://open.spotify.com/");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

		// Search box
		WebElement searchBox = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//input[@placeholder='What do you want to play?']")));
		searchBox.sendKeys("imrankhan");
		searchBox.sendKeys(org.openqa.selenium.Keys.ENTER);

		WebElement songsChip = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//button[@role='checkbox' and .//span[text()='Songs']]")));
		songsChip.click();

		// Song titles
		wait.until(ExpectedConditions.presenceOfElementLocated(
				By.xpath("//div[@data-testid='tracklist-row']")));
		List<WebElement> titles = driver.findElements(
				By.xpath("//div[@data-testid='tracklist-row']//a[contains(@href,'/track/')]"));

		List<String> songNames = new ArrayList<>();
		for (WebElement title : titles)
		{
			songNames.add(title.getText());
		}

		System.out.println("Total songs: " + songNames.size());
		for (int i = 0; i < songNames.size(); i++)
		{
			System.out.println((i + 1) + ". " + songNames.get(i));
		}

		driver.quit(); 
	}
	//------------------------------------------------------------------------------------------------------
	
}