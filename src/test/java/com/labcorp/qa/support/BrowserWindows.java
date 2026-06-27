package com.labcorp.qa.support;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Set;

public final class BrowserWindows {
    private BrowserWindows() {
    }

    public static Set<String> currentHandles(WebDriver driver) {
        return driver.getWindowHandles();
    }

    public static void switchToNewWindowIfOpened(WebDriver driver, Set<String> existingHandles) {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(webDriver -> webDriver.getWindowHandles().size() > existingHandles.size());
        } catch (TimeoutException ignored) {
            return;
        }
        driver.getWindowHandles().stream()
                .filter(handle -> !existingHandles.contains(handle))
                .findFirst()
                .ifPresent(handle -> driver.switchTo().window(handle));
    }
}
