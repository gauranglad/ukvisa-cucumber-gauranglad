package gov.uk.check.visa.pages;

import gov.uk.check.visa.utilities.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class FamilyImmigrationStatusPage extends Utility {

    public void selectImmigrationStatus(String status) {
        clickOnElement(driver.findElement(By.xpath("//div[@class='govuk-radios']//div//label[text()='" + status + "']")));
    }
    @FindBy(xpath = "//h2[contains(text(),'You’ll need a visa to join your family or partner ')]")
    WebElement familyImmigrationStatusText;

    public String getFamilyImmigrationStatusText() {
        return getTextFromElement(familyImmigrationStatusText);
    }
}
