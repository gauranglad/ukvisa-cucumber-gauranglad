package gov.uk.check.visa.pages;

import gov.uk.check.visa.utilities.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class WorkTypePage  extends Utility {

    public void selectJobType(String jobType) {
        WebElement driverJobType= driver.findElement(By.xpath("//div[@class='govuk-radios']//div//label[text()='"+jobType+"']") );
        driverJobType.click();
    }
}
