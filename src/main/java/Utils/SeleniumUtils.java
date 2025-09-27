package Utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class SeleniumUtils extends WebUIBaseClass{

    private static Logger log = LogManager.getLogger(SeleniumUtils.class.getName());

public static void click(WebElement element){
    log.info("Clicking on element");
    if(!element.isDisplayed() || !element.isEnabled()){
        wait.until(ExpectedConditions.visibilityOf(element));
        wait.until(ExpectedConditions.elementToBeClickable(element));
    }
    element.click();
}
}
