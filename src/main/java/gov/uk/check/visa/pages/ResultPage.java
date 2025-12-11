package gov.uk.check.visa.pages;

import gov.uk.check.visa.utilities.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.security.cert.X509Certificate;

public class ResultPage  extends Utility {

    @FindBy(xpath = "//div[@class='gem-c-heading govuk-!-margin-bottom-6']//h2")
    WebElement resultText;

    public String getResultText() {
        return getTextFromElement(resultText);
    }

    @FindBy (xpath = "//h2[normalize-space()='You need a visa to work in health and care']")
    WebElement workCareText;

    public String getWorkCareText() {
        return getTextFromElement(workCareText);
    }

    @FindBy(xpath = "//h2[contains(text(),'You’ll need a visa to join your family or partner ')]")
    WebElement familyPartnerText;

    public String getFamilyPartnerText() {
        return getTextFromElement(familyPartnerText);
    }
}
