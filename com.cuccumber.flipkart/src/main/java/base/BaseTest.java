package base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;
import utils.ConfigReader;

	public class BaseTest {

	    // ThreadLocal for parallel execution support
	    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

	    // Getter for WebDriver
	    public static WebDriver getDriver() {
	        return driver.get();
	    }

	    // Initialize the driver
	    public static void initializeDriver() {
	        String browser = ConfigReader.getProperty("browser");

	        if (browser.equalsIgnoreCase("chrome")) {
	            WebDriverManager.chromedriver().setup();
	            driver.set(new ChromeDriver());
	        } else if (browser.equalsIgnoreCase("firefox")) {
	            WebDriverManager.firefoxdriver().setup();
	            driver.set(new FirefoxDriver());
	        } else {
	            throw new RuntimeException("Unsupported browser: " + browser);
	        }

	        getDriver().manage().window().maximize();
	        getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	    }

	    // Quit the driver
	    public static void quitDriver() {
	        if (getDriver() != null) {
	            getDriver().quit();
	            driver.remove(); // Remove thread-local value
	        }
	    }
	}



