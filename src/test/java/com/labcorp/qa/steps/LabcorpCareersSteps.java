package com.labcorp.qa.steps;

import com.labcorp.qa.config.TestConfig;
import com.labcorp.qa.pages.ApplyPage;
import com.labcorp.qa.pages.CareersSearchPage;
import com.labcorp.qa.pages.HomePage;
import com.labcorp.qa.pages.JobDetailsPage;
import com.labcorp.qa.support.BrowserWindows;
import com.labcorp.qa.support.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;

import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

public class LabcorpCareersSteps {
    private final WebDriver driver = DriverFactory.getDriver();
    private final HomePage homePage = new HomePage(driver);
    private final CareersSearchPage careersSearchPage = new CareersSearchPage(driver);
    private final JobDetailsPage jobDetailsPage = new JobDetailsPage(driver);
    private final ApplyPage applyPage = new ApplyPage(driver);

    @Given("I open the Labcorp home page in Chrome")
    public void openLabcorpHomePage() {
        homePage.open();
    }

    @When("I navigate to Careers from the home page")
    public void navigateToCareers() {
        homePage.goToCareers();
        careersSearchPage.openCareersLandingIfNeeded();
    }

    @When("I search Careers for the configured position")
    public void searchCareersForConfiguredPosition() {
        careersSearchPage.searchConfiguredPosition();
    }

    @When("I open the configured job posting from the results")
    public void openConfiguredJobPosting() {
        careersSearchPage.openConfiguredJobPosting();
    }

    @Then("the job posting displays the expected title, location, and job id")
    public void assertJobCoreFields() {
        jobDetailsPage.assertExpectedDetails();
    }

    @Then("the job posting contains the expected assessment text")
    public void assertJobContent() {
        jobDetailsPage.assertExpectedContent();
    }

    @When("I click Apply Now from the job posting")
    public void clickApplyNow() {
        Set<String> existingHandles = BrowserWindows.currentHandles(driver);
        jobDetailsPage.clickApplyNow();
        BrowserWindows.switchToNewWindowIfOpened(driver, existingHandles);
    }

    @Then("the apply page displays matching job details")
    public void assertApplyPageDetails() {
        applyPage.assertMatchingDetails();
    }

    @When("I return to the Labcorp job search")
    public void returnToJobSearch() {
        driver.navigate().to(TestConfig.get("careersUrl") + "/search-results?keywords=" + TestConfig.get("searchTerm").replace(" ", "%20"));
    }

    @Then("I am back on the Careers search page")
    public void assertBackOnSearchPage() {
        assertThat(careersSearchPage.isSearchPage()).isTrue();
    }
}
