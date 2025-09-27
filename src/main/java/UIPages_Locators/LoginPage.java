package UIPages_Locators;

import Utils.Config;
import Utils.SeleniumUtils;
import Utils.WebUIBaseClass;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import java.io.IOException;


public class LoginPage extends WebUIBaseClass {
    WebDriver driver;
    Config config = new Config();
    private static final Logger log = LogManager.getLogger(LoginPage.class);

    //private final Logger log;

    public LoginPage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver,this);
       // log = LogManager.getLogger(LoginPage.class.getName());
    }

    @FindBy(xpath = "//input[@name='username']")
    WebElement userName;

    @FindBy(xpath = "//input[@name='password']")
    WebElement password;

    @FindBy(xpath = "//button[@type='submit']")
    WebElement loginButton;

    @FindBy(xpath = "(//span[@class='oxd-text oxd-text--span oxd-input-field-error-message oxd-input-group__message'])[1]")
    WebElement userNameErrorMsg;

    @FindBy(xpath = "(//span[@class='oxd-text oxd-text--span oxd-input-field-error-message oxd-input-group__message'])[2]")
    WebElement passwordErrorMsg;

    public void checkUrl() throws IOException {
        log.info("Checking url of login page");
        System.out.println(driver.getCurrentUrl());
        String currentUrl = driver.getCurrentUrl();
        assert currentUrl != null;
        Assert.assertTrue(currentUrl.contains("login"));
       // System.out.println(getData(TestDataSheet,"HomePage","gatewaySerial").get(0));
    }

    public void checkErrorMessage(){
        log.info("Checking error message for empty field");
        SeleniumUtils.click(loginButton);

        Assert.assertTrue(userNameErrorMsg.isDisplayed());
        Assert.assertTrue(passwordErrorMsg.isDisplayed());

        log.info("Error messages are displayed when login without input fields");

    }
}
