package com.labcorp.qa.pages;

import com.labcorp.qa.config.TestConfig;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import static org.assertj.core.api.Assertions.assertThat;

public class JobDetailsPage extends BasePage {
    private final By jobTitle = By.cssSelector("[data-ph-at-id='job-title'], h1");
    private final By applyNow = By.cssSelector("a[data-ph-at-id='apply-link']");
    private final By seeAll = By.xpath("//button[normalize-space()='See all']");
    private final By body = By.tagName("body");
    private final By locationPopup = By.cssSelector("div.popup-content-block");
    private final By closeBtn = By.xpath("(//button[contains(@class,'close')]//i[@class='icon icon-cancel'])[1]");

    public JobDetailsPage(WebDriver driver) {
        super(driver);
    }

    public void assertExpectedDetails() {
        waits.pageContains(TestConfig.get("jobTitle"));
        String text = waits.visible(body).getText();
        assertThat(waits.visible(jobTitle).getText()).contains(TestConfig.get("jobTitle"));
        waits.visible(seeAll).click();
        String location = waits.visible(locationPopup).getText();
        assertThat(location).contains(TestConfig.get("jobLocation"));
        waits.visible(closeBtn).click();
        assertThat(text).contains(TestConfig.get("jobId"));
    }

    public void assertExpectedContent() {
        String text = waits.visible(body).getText();
        assertThat(text).contains(TestConfig.get("assertion1"));
        assertThat(text).contains(TestConfig.get("assertion2"));
        assertThat(text).contains(TestConfig.get("assertion3"));
        assertThat(text).contains(TestConfig.get("assertion4"));
    }

    public void clickApplyNow() {
    	waits.scrollToElement(applyNow);
        waits.jsClick(applyNow);
    }
}
