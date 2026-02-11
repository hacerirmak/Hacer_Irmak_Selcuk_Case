package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Insider Careers - Quality Assurance sayfası Page Object.
 */
public class QACareersPage extends BasePage {

    public static final String URL = "https://insiderone.com/careers/quality-assurance/";

    // --- Sayfa Elementleri ---
    private static final By PAGE_TITLE_HEADING = By.xpath("//h1[contains(text(),'Quality')]");
    private static final By SEE_ALL_QA_JOBS_BUTTON = By.cssSelector(
            "a[href*='careers/open-positions'][href*='qualityassurance']"
    );

    public QACareersPage(WebDriver driver) {
        super(driver);
    }

    public QACareersPage open() {
        navigateTo(URL);
        waitForPageLoad();
        acceptOrDeclineCookies();
        return this;
    }

    public boolean isQaCareersPageLoaded() {
        return isElementDisplayed(PAGE_TITLE_HEADING);
    }

    public void clickSeeAllQaJobs() {
        scrollToElement(SEE_ALL_QA_JOBS_BUTTON);
        clickElement(SEE_ALL_QA_JOBS_BUTTON);
    }
}