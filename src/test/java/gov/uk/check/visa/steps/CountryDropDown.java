package gov.uk.check.visa.steps;

import gov.uk.check.visa.pages.CountryPage;
import io.cucumber.java.en.Then;
import org.testng.Assert;
import java.util.List;
import java.util.stream.Collectors;

public class CountryDropDown {
    @Then("I can see following country into dropdown")
    public void iCanSeeFollowingCountryIntoDropdown(List<String> expectedCountries) {
        List<String> actualCountries = new CountryPage().getCountry().stream()
                .map(String::toLowerCase)
                .map(String::trim)
                .collect(Collectors.toList());;
//        System.out.println(expectedCountries);
        for (String expected : expectedCountries) {
            expected = expected.toLowerCase().trim();

            Assert.assertTrue(actualCountries.contains(expected), "Country "+expected+" is not present in the dropdown");
        }
    }
}
