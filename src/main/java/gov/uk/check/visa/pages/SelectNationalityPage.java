package gov.uk.check.visa.pages;

import gov.uk.check.visa.utilities.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SelectNationalityPage extends Utility {

    @FindBy(id = "response")
    WebElement nationalityDropDown;

    public void selectNationality(String nationality) {
        selectByVisibleTextFromDropDown(nationalityDropDown, nationality);
    }
}
