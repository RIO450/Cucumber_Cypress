package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Loginpage {

    WebDriver driver;

    // === Constructor ===
    public Loginpage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // === Web Elements ===
    @FindBy(xpath = "//div[@class='H6-NpN _3N4_BX']")
    private WebElement loginButton;

    @FindBy(xpath = "//input[@class='r4vIwl BV+Dqf']")
    private WebElement phoneNumberInput;

    @FindBy(xpath = "//button[@class='QqFHMw twnTnD _7Pd1Fp']")
    private WebElement otpButton;

    @FindBy(xpath = "//*[contains(text(),'Maximum attempts reached. Retry in 24 hours.')]")
    private WebElement warningMessage;

    // === Actions ===
    public void clickLoginButtonIfVisible() {
        try {
            if (loginButton.isDisplayed()) {
                loginButton.click();
            }
        } catch (Exception e) {
            System.out.println("Login button not visible: " + e.getMessage());
        }
    }

    public void enterPhoneNumber(String phoneNumber) {
        phoneNumberInput.sendKeys(phoneNumber);
    }

    public void clickRequestOtp() {
        otpButton.click();
    }

    public String getWarningMessage() {
        return warningMessage.getText();
    }
}
