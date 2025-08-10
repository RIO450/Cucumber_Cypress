package stepdefinations;

import base.BaseTest;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.Loginpage;

public class LoginSteps extends BaseTest {

    private Loginpage loginPage;

    @Given("I am on Flipkart login page")
    public void i_am_on_login_page() {
        BaseTest.getDriver().get("https://www.flipkart.com");
        loginPage = new Loginpage(BaseTest.getDriver());
        loginPage.clickLoginButtonIfVisible();
    }

    @When("I enter phone number {string}")
    public void i_enter_phone_number(String phone) {
        loginPage.enterPhoneNumber(phone);
    }

    @And("I request OTP")
    public void i_request_otp() {
        loginPage.clickRequestOtp();
    }

    @Then("I should see warning message {string}")
    public void i_should_see_warning_message(String expectedMessage) {
        String actualMessage = loginPage.getWarningMessage();
        if (!actualMessage.equals(expectedMessage)) {
            throw new AssertionError("Expected message: '" + expectedMessage + "' but found: '" + actualMessage + "'");
        }
    }
}
