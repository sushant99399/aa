package AutoWebUI;

import UIPages_Locators.LoginPage;
import Utils.WebUIBaseClass;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import java.io.IOException;

@Listeners(Utils.ExtentReportManager.class)
public class Login extends WebUIBaseClass {

    @BeforeTest
    public void setUo(){
        initialize();
       // LoginPage l = new LoginPage(driver);
        lp = new LoginPage(driver);
    }

    @Test(priority = 1)
    public void UI_CheckCurrentUrl() throws IOException {
        lp.checkUrl();
    }

    @Test(priority = 2)
    public void UI_CheckErrorMessageForEmptyFields(){
        lp.checkErrorMessage();
    }
}
