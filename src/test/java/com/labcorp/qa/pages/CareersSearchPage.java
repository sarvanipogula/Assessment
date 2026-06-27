package com.labcorp.qa.pages;

import com.labcorp.qa.config.TestConfig;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

public class CareersSearchPage extends BasePage {
    private final By keywordInput = By.cssSelector("input[placeholder*='Search'], input[aria-label*='Search']");
    private final By searchButton = By.xpath("//button[contains(.,'Search') or @aria-label='Search button']");

    public CareersSearchPage(WebDriver driver) {
        super(driver);
    }

    public void openCareersLandingIfNeeded() {
        if (!driver.getCurrentUrl().contains("careers.labcorp.com")) {
            driver.get(TestConfig.get("careersUrl"));
        }
        waits.documentReady();
    }

    public void searchConfiguredPosition() {
        waits.visible(keywordInput).sendKeys(TestConfig.get("searchTerm"));
        try {
            click(waits.clickable(searchButton));
        } catch (RuntimeException ignored) {
            waits.visible(keywordInput).sendKeys(Keys.ENTER);
        }
        waits.pageContains(TestConfig.get("jobTitle"));
    }

    public void openConfiguredJobPosting() {
        By configuredJob = By.xpath("//a[@data-ph-at-job-id-text='" + TestConfig.get("jobId") + "' or contains(.,'" + TestConfig.get("jobTitle") + "')]");
        try {
            click(waits.clickable(configuredJob));
        } catch (RuntimeException exception) {
            driver.get("https://careers.labcorp.com" + TestConfig.get("jobDetailPath"));
        }
        waits.pageContains(TestConfig.get("jobTitle"));
    }

    public boolean isSearchPage() {
        return driver.getCurrentUrl().contains("search-results");
    }
}
