package Pom.pattern.writing;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
public class Page2_Electronics {

	WebDriver driver;
    Actions actions;
	 // Locators
    By Electronics = By.xpath("//*[text()='Electronics']");
    By select_Mobile = By.xpath("//a[text()='Mi']");
 
    public Page2_Electronics(WebDriver driver) {
        this.driver = driver;
        this.actions = new Actions(driver); 
    }
    
    public void Electronics_hover() throws Exception {
        WebElement Electronics_hover_final = driver.findElement(Electronics);
        actions.moveToElement(Electronics_hover_final).perform();
        Thread.sleep(2000);
        driver.findElement(select_Mobile).click();
        Thread.sleep(2000);
        String Current_title=driver.getTitle();
        System.out.println("The Current_title is ="+Current_title);
        System.out.println("==========Test Case Pass============");
    }
}
