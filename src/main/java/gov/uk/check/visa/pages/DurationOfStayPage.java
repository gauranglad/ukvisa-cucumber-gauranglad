package gov.uk.check.visa.pages;

import gov.uk.check.visa.utilities.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class DurationOfStayPage extends Utility {

    public void selectDurationOfStay(String duration) {

        WebElement durationStay = driver.findElement(By.xpath("//div[@class='govuk-radios']//label[text()='" + duration + "']"));
        durationStay.click();
    }
}
