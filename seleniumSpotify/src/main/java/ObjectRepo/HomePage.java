package ObjectRepo;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import GenericLibraries.WebDriverUtility;

/** Page Object: Spotify web player home / search bar. */
public class HomePage {

    private final WebDriverUtility webUtil;

    @FindBy(xpath = "//input[@placeholder='What do you want to play?']")
    private WebElement searchBox;
    
    @FindBy(xpath = "//button[@role='checkbox' and .//span[text()='Songs']]")
    		private WebElement songs;

    public HomePage(WebDriver driver) {
        PageFactory.initElements(driver, this);
        this.webUtil = new WebDriverUtility(driver);
    }

    public void searchFor(String text) {
        WebElement box = webUtil.waitForClickable(
                By.xpath("//input[@placeholder='What do you want to play?']"));
        box.click();
        box.clear();
        box.sendKeys(text);
        box.sendKeys(Keys.ENTER);
        webUtil.click(By.xpath("//button[@role='checkbox' and .//span[text()='Songs']]"));
    }
}
