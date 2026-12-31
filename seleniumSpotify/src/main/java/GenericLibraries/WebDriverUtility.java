package GenericLibraries;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/** Generic library: reusable Selenium helper methods (waits, JS click, screenshot...). */
public class WebDriverUtility {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public WebDriverUtility(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(PropertyUtility.getInt("explicitWait")));
    }

    public void maximizeWindow() {
        driver.manage().window().maximize();
    }

    public void waitForPageLoad() {
        wait.until(d -> ((JavascriptExecutor) d)
                .executeScript("return document.readyState").equals("complete"));
    }

    public WebElement waitForVisibility(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public WebElement waitForClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public List<WebElement> waitForAllVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
    }

    /** Waits until at least {@code count} elements matching the locator are present. */
    public List<WebElement> waitForMinElements(By locator, int count) {
        return wait.until(d -> {
            List<WebElement> els = d.findElements(locator);
            return els.size() >= count ? els : null;
        });
    }

    public void type(By locator, String text) {
        WebElement el = waitForClickable(locator);
        el.clear();
        el.sendKeys(text);
    }

    public void click(By locator) {
        waitForClickable(locator).click();
    }

    public void jsClick(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    public void scrollIntoView(WebElement element) {
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block:'center'});", element);
    }

    public void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /** Takes a screenshot into ./screenshots and returns the saved path. */
    public String takeScreenshot(String name) {
        try {
            String time = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            Path dir = Paths.get("screenshots");
            Files.createDirectories(dir);
            Path dest = dir.resolve(name + "_" + time + ".png");
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(src.toPath(), dest, StandardCopyOption.REPLACE_EXISTING);
            return dest.toAbsolutePath().toString();
        } catch (IOException e) {
            throw new RuntimeException("Could not save screenshot", e);
        }
    }

    /** Static variant so the listener can use it with the shared driver. */
    public static String takeScreenshot(WebDriver driver, String name) {
        return new WebDriverUtility(driver).takeScreenshot(name);
    }
}
