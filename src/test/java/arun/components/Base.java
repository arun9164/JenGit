package arun.components;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Base {
    public WebDriver driver;

    public WebDriver initializeDriver() throws IOException {
        if (driver == null) {
            Properties prop = new Properties();
            FileInputStream fis = new FileInputStream("src/main/java/arun/dataprovider/config.property");
            prop.load(fis);

            String browserName = System.getProperty("browser") != null ? System.getProperty("browser") : prop.getProperty("browser");
            System.out.println("Browser Name from Properties File: " + browserName);

            if (browserName.equalsIgnoreCase("chrome")) {
                driver = new ChromeDriver();
            } else if (browserName.equalsIgnoreCase("firefox")) {
                driver = new FirefoxDriver();
            } else if (browserName.equalsIgnoreCase("safari")) {
                driver = new SafariDriver();
            }

            driver.manage().window().maximize();
        }
        return driver;
    }

    @BeforeMethod(alwaysRun = true)
    public void launchApplication() throws IOException {
        driver = initializeDriver();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
