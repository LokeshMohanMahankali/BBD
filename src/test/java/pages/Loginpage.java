package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Loginpage {

	WebDriver driver;
	
	// Locators
	By username = By.xpath("//input[contains(@id,\"email\")]");
	By password = By.xpath("//input[contains(@id,\"password\")]");
	By button = By.xpath("//button[text()=\"Sign In\"]");
	
	public Loginpage(WebDriver driver) {
		this.driver = driver;
		System.out.println("driver");
	}
	
	public void enterUsername(String uname) {
		driver.findElement(username).sendKeys(uname);
	}
	
	public void enterpassword(String pwd) {
		driver.findElement(password).sendKeys(pwd);
	}
	
	public void clickLogin() {
		driver.findElement(button).click();
	}
}
