package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import pages.Loginpage;
import utiles.DriverFactory;

public class Loginsteps {

	Loginpage loginpage = new Loginpage(DriverFactory.getDriver());
	
	@Given("user is on login page")
	public void user_is_on_login() {
		DriverFactory.getDriver().get("https://dev.ovelo.ai/signin");
	}
	
	@When("user enter valid username and password")
	public void user_enter_valid_username_and_password() {
		loginpage.enterUsername("ott@maildrop.cc");
		loginpage.enterpassword("Engro@123");
	}
	
	@When("click on login button")
	public void click_on_login_button() {
		loginpage.clickLogin();
	}
	
}
