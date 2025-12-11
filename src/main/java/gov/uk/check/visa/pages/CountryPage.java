package gov.uk.check.visa.pages;

import gov.uk.check.visa.utilities.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class CountryPage extends Utility {
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    public List<String> getCountry(){
       List<WebElement> country = driver.findElements(By.id("response"));
        List<String> names = new ArrayList<>();
        wait.until(ExpectedConditions.visibilityOfAllElements(country));
         for (WebElement countries : country){
             names.add(countries.getText().toLowerCase());
         }
         return names;
    }
}
