package Pom.pattern.writing;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class BaseClassTest {

	public static WebDriver driver;

    public void setUp() throws Exception {
    	ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
        options.setExperimentalOption("useAutomationExtension", false);
        options.addArguments("--disable-notifications"); 
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--start-maximized");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        Thread.sleep(3000);
        driver.get("https://www.flipkart.com/");
        Thread.sleep(1000);
    }

    public void tearDown() {
        driver.quit();
    }
}
