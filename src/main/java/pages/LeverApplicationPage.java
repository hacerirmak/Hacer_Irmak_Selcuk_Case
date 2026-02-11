package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Lever iş başvuru sayfası (jobs.lever.co) Page Object.
 */
public class LeverApplicationPage extends BasePage {

    // --- Sayfa Elementleri ---
    private static final By APPLY_BUTTON = By.cssSelector("a.postings-btn[href*='/apply']");
    private static final By JOB_TITLE = By.cssSelector("div.posting-headline h2");

    public LeverApplicationPage(WebDriver driver) {
        super(driver);
    }

    public void waitForPageToLoad() {
        waitForPageLoad();
    }

    public boolean isLeverPage() {
        return getCurrentUrl().contains("jobs.lever.co");
    }

    public boolean isApplyButtonDisplayed() {
        return isElementDisplayed(APPLY_BUTTON);
    }

    public String getJobTitle() {
        return getText(JOB_TITLE);
    }
}