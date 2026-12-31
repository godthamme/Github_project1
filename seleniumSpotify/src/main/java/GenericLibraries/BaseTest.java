package GenericLibraries;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Optional;

public class BaseTest {

    public static WebDriver driver;
    protected WebDriverUtility webUtil;

    @BeforeClass
    public void bc(@Optional("chrome") String browser) {
        if (browser.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
        } else if (browser.equalsIgnoreCase("edge")) {
            driver = new EdgeDriver();
        } else {
            driver = new ChromeDriver();
        }

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(PropertyUtility.getInt("implicitWait")));
        webUtil = new WebDriverUtility(driver);
        driver.get(PropertyUtility.get("url"));
    }

    @AfterClass(alwaysRun = true)
    public void ac() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}