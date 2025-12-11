package gov.uk.check.visa.pages;

import gov.uk.check.visa.utilities.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ReasonForTravelPage extends Utility {

    public void selectReasonForTravel(String reason) {
        WebElement reasonOption= driver.findElement(By.xpath("//div[@class='govuk-radios']//div//label[text()='"+reason+"']"));
        reasonOption.click();
    }

}
