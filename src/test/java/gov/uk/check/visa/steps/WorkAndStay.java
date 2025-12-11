package gov.uk.check.visa.steps;

import gov.uk.check.visa.pages.DurationOfStayPage;
import gov.uk.check.visa.pages.ReasonForTravelPage;
import gov.uk.check.visa.pages.ResultPage;
import gov.uk.check.visa.pages.WorkTypePage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.testng.Assert;

public class WorkAndStay {
    @And("I select reason of visit")
    public void iSelectReasonOfVisit() {
        new ReasonForTravelPage().selectReasonForTravel("Work, academic visit or business");
    }

    @And("I select intended stay duration")
    public void iSelectIntendedStayDuration() {
        new DurationOfStayPage().selectDurationOfStay("longer than 6 months");
    }

    @And("I select work type")
    public void iSelectWorkType() {
        new WorkTypePage().selectJobType("Health and care professional");
    }

    @Then("I should see coming to UK for work and stay message")
    public void iShouldSeeComingToUKForWorkAndStayMessage() {
        Assert.assertEquals(new ResultPage().getWorkCareText(), "You need a visa to work in health and care", "Error message not displayed");
    }
}
