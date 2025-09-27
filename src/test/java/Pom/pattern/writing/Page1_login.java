package Pom.pattern.writing;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;

public class Page1_login {

	WebDriver driver;
    Actions actions;
	 // Locators
    By login_hover = By.xpath("//span[text()='Login']");
    By Sign_Up = By.xpath("//span[text()='Sign Up']");
    By login_Credentials=By.xpath("(//input[@type='text'])[2]");
    By click_login_Button=By.xpath("//*[text()='CONTINUE']");
    By validate_error=By.xpath("//*[text()='Please enter a valid Mobile number']");

    // Constructor
    public Page1_login(WebDriver driver) {
        this.driver = driver;
        this.actions = new Actions(driver); // initialize Actions class
    }
    
    public void login_hover() {
        WebElement login_hover_final = driver.findElement(login_hover);
        actions.moveToElement(login_hover_final).perform();
    }

    public void click_Sign_Up() {
        WebElement Sign_Up_final = driver.findElement(Sign_Up);
        Sign_Up_final.click();
    }
    public void loginCredentials(String mob_NO) {
    	driver.findElement(login_Credentials).sendKeys(mob_NO);
    	driver.findElement(click_login_Button).click();
    }
    public void validateErrorMessage() {
    	String exp_error="Please enter a valid Mobile number";
    	String act_error=driver.findElement(validate_error).getText();
    	System.out.println("The Messgae Is = "+act_error);
    	Assert.assertEquals(act_error, exp_error);
    	System.out.println("----------Validation passed---------");
}
}