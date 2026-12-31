package Hardcoding;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Spotifylogin2 
{
    public static void main(String[] args) throws Exception 
    {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://open.spotify.com/");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        Thread.sleep(3000);
        // Close the cookie banner if it appears
        try {
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//div[@id='onetrust-close-btn-container']/button"))).click();
        } catch (Exception e) {
            System.out.println("Cookie banner not shown");
        }

        // Click on Pritam (wait until the card is ready)
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@data-encore-id='card'][.//*[text()='Pritam']]//div[@role='button']"))).click();
        
        
    
        
        // Wait until at least 5 song rows are loaded
        List<WebElement> songs = wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(
                By.xpath("//div[@data-testid='tracklist-row']"), 4));

        // Print the top 5 songs
        for (int i = 0; i < 5; i++) 
        {
            // Split the row text into separate lines
            String[] data = songs.get(i).getText().split("\n");

            String name = data[1];                   // second line
            String views = data[data.length - 2];    // second last line
            String duration = data[data.length - 1]; // last line

            System.out.println((i + 1) + ". " + name + " | " + views + " | " + duration);
        }

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@data-testid='home-button']"))).click();
        
        driver.findElement(By.xpath("//div[@data-encore-id='card'][.//*[text()='A.R. Rahman']]//div[@role='button']")).click();
        
        // Wait until at least 5 song rows are loaded
        List<WebElement> songs1 = wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(
                By.xpath("//div[@data-testid='tracklist-row']"), 4));

        // Print the top 5 songs
        for (int i = 0; i < 5; i++) 
        {
            // Split the row text into separate lines
            String[] data = songs1.get(i).getText().split("\n");

            String name = data[1];                   // second line
            String views = data[data.length - 2];    // second last line
            String duration = data[data.length - 1]; // last line

            System.out.println((i + 1) + ". " + name + " | " + views + " | " + duration);
        }
        	driver.quit();
        	
    }
}