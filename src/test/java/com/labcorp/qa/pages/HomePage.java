package com.labcorp.qa.pages;

import com.labcorp.qa.config.TestConfig;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {
    private final By careersLink = By.linkText("Careers");
    private final By acceptCookies = By.cssSelector("button[id*='accept'], button[aria-label*='Accept']");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get(TestConfig.get("baseUrl"));
        waits.documentReady();
        dismissCookieBannerIfPresent();
    }

    public void goToCareers() {
        click(waits.clickable(careersLink));
    }

    private void dismissCookieBannerIfPresent() {
        try {
            click(waits.clickable(acceptCookies));
        } catch (RuntimeException ignored) {
            // Cookie banner is regional and may not be shown in every run.
        }
    }
}
