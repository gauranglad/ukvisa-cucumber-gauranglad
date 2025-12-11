package gov.uk.check.visa.steps;

import gov.uk.check.visa.pages.ReasonForTravelPage;
import gov.uk.check.visa.pages.ResultPage;
import gov.uk.check.visa.pages.SelectNationalityPage;
import gov.uk.check.visa.pages.StartPage;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class VisaConfirmation {

    @Given("I am on homepage")
    public void iAmOnHomepage() {

    }
    @When("I click on start button")
    public void iClickOnStartButton() {
       new StartPage().clickStartNow();
    }

//    @And("I select nationality")
//    public void iSelectNationality() {
//       new SelectNationalityPage().selectNationality("Australia");
//    }

    @And("I click on continue button")
    public void iClickOnContinueButton() {
       new StartPage().clickNextStepButton();
    }

    @And("I select reason for visit")
    public void iSelectReasonForVisit() {
       new ReasonForTravelPage().selectReasonForTravel("Tourism or visiting family and friends");
    }

    @Then("I should see visa confirmation message")
    public void iShouldSeeVisaConfirmationMessage() {
        Assert.assertEquals(new ResultPage().getResultText(), "You'll need an electronic travel authorisation (ETA) or a visa", "Error message not displayed");
    }


}
