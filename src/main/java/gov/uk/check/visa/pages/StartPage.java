package gov.uk.check.visa.pages;

import gov.uk.check.visa.utilities.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class StartPage extends Utility {

    @FindBy(xpath = "//a[@class='gem-c-button govuk-button govuk-button--start']")
    WebElement startNowButton;

    public void clickStartNow() {
        clickOnElement(startNowButton);
    }

    @FindBy(xpath = "//button[normalize-space()='Continue']")
    WebElement continueButton;

    public void clickNextStepButton() {
        clickOnElement(continueButton);
    }


}
