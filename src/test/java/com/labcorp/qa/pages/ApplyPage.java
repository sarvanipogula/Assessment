package com.labcorp.qa.pages;

import com.labcorp.qa.config.TestConfig;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import static org.assertj.core.api.Assertions.assertThat;

public class ApplyPage extends BasePage {
    private final By body = By.tagName("body");

    public ApplyPage(WebDriver driver) {
        super(driver);
    }

    public void assertMatchingDetails() {
        waits.pageContains(TestConfig.get("applyPageAssert"));
        String text = waits.visible(body).getText();
        assertThat(text).contains(TestConfig.get("jobTitle"));
    }
}
