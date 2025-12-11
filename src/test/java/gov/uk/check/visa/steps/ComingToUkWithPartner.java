package gov.uk.check.visa.steps;

import gov.uk.check.visa.pages.FamilyImmigrationStatusPage;
import gov.uk.check.visa.pages.ReasonForTravelPage;
import gov.uk.check.visa.pages.ResultPage;
import gov.uk.check.visa.pages.SelectNationalityPage;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.testng.Assert;

public class ComingToUkWithPartner {
    @And("I select reason of visit UK with partner")
    public void iSelectReasonOfVisitUKWithPartner() {
     new ReasonForTravelPage().selectReasonForTravel("Join partner or family for a long stay");
    }

    @And("I select uk immigration status")
    public void iSelectUkImmigrationStatus() {
     new FamilyImmigrationStatusPage().selectImmigrationStatus("Yes");
    }

    @Then("I should verify message {string}")
    public void iShouldVerifyMessage(String arg0) {
        Assert.assertEquals(new ResultPage().getFamilyPartnerText(), "You’ll need a visa to join your family or partner in the UK", "Text not matched");
    }

    @And("I select nationality as {string}")
    public void iSelectNationalityAs(String nationality) {
        new SelectNationalityPage().selectNationality(nationality);
    }
}
