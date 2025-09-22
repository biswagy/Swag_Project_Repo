package com.qa.swag.base;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import com.qa.swag.util.TestUtil;

public class TestBase {
    public static WebDriver driver;
    public static Properties prop;
    
    public TestBase() {
        try {
            prop = new Properties();
            // Use relative path instead of absolute path for better portability
            FileInputStream ip = new FileInputStream(System.getProperty("user.dir") + 
                "/src/main/java/com/qa/swag/config/config.properties");
            prop.load(ip);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void initializeDriver() { // Changed to lowercase for Java naming convention
        String browserName = prop.getProperty("browser");
        
        if (browserName == null) {
            browserName = "chrome"; // default browser
        }
        
        switch (browserName.toLowerCase()) {
            case "chrome":
            	System.setProperty("webdriver.chrome.driver",
            	System.getProperty("user.dir") + "/src/test/resources/drivers/chromedriver.exe");

                driver = new ChromeDriver();
                break;
            case "firefox":
            	System.setProperty("webdriver.gecko.driver",
            	System.getProperty("user.dir") + "/src/test/resources/drivers/geckodriver.exe");
                driver = new FirefoxDriver();
                break;
            default:
                throw new IllegalArgumentException("Unsupported browser: " + browserName);
        }
        
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(TestUtil.PAGE_LOAD_TIMEOUT));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(TestUtil.IMPLICIT_WAIT));
        
        driver.get(prop.getProperty("url"));
    }
    
    // Add a method to quit driver
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

}