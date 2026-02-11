package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

    public static final String URL = "https://insiderone.com/";

    private static final By NAVBAR = By.cssSelector("header.header-insiderone");
    private static final By NAV_LOGO = By.cssSelector("header .header-logo a");
    private static final By HERO_SECTION = By.cssSelector("section.homepage-hero");
    private static final By SOCIAL_PROOF_SECTION = By.cssSelector("section.homepage-social-proof");
    private static final By CORE_DIFFERENTIATORS_SECTION = By.cssSelector("section.homepage-core-differentiators");
    private static final By CAPABILITIES_SECTION = By.cssSelector("section.homepage-capabilities");
    private static final By AI_SECTION = By.cssSelector("section.homepage-insider-one-ai");
    private static final By CHANNELS_SECTION = By.cssSelector("section.homepage-channels");
    private static final By CASE_STUDY_SECTION = By.cssSelector("section.homepage-case-study");
    private static final By ANALYST_SECTION = By.cssSelector("section.homepage-analyst");
    private static final By INTEGRATIONS_SECTION = By.cssSelector("section.homepage-integrations");
    private static final By RESOURCES_SECTION = By.cssSelector("section.homepage-resources");
    private static final By CTA_SECTION = By.cssSelector("section.homepage-call-to-action");
    private static final By FOOTER = By.cssSelector("footer");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public HomePage open() {
        navigateTo(URL);
        waitForPageLoad();
        acceptOrDeclineCookies();
        return this;
    }

    public boolean isHomePageLoaded() {
        return getCurrentUrl().contains("insiderone.com");
    }

    public boolean isNavbarDisplayed() {
        return isElementDisplayed(NAVBAR);
    }

    public boolean isLogoDisplayed() {
        return isElementDisplayed(NAV_LOGO);
    }

    public boolean isHeroSectionDisplayed() {
        return isElementDisplayed(HERO_SECTION);
    }

    public boolean isSocialProofSectionDisplayed() {
        return isElementDisplayed(SOCIAL_PROOF_SECTION);
    }

    public boolean isCoreDifferentiatorsSectionDisplayed() {
        return isElementDisplayed(CORE_DIFFERENTIATORS_SECTION);
    }

    public boolean isCapabilitiesSectionDisplayed() {
        return isElementDisplayed(CAPABILITIES_SECTION);
    }

    public boolean isAiSectionDisplayed() {
        return isElementDisplayed(AI_SECTION);
    }

    public boolean isChannelsSectionDisplayed() {
        return isElementDisplayed(CHANNELS_SECTION);
    }

    public boolean isCaseStudySectionDisplayed() {
        return isElementDisplayed(CASE_STUDY_SECTION);
    }

    public boolean isAnalystSectionDisplayed() {
        return isElementDisplayed(ANALYST_SECTION);
    }

    public boolean isIntegrationsSectionDisplayed() {
        return isElementDisplayed(INTEGRATIONS_SECTION);
    }

    /**
     * Resources bölümü "fadeInUp-scroll" animasyonu kullanıyor.
     * Sayfa scroll edilmeden opacity:0 kalır. Bu yüzden scroll ile kontrol edilir.
     */
    public boolean isResourcesSectionDisplayed() {
        return isElementDisplayedWithScroll(RESOURCES_SECTION);
    }

    public boolean isCtaSectionDisplayed() {
        return isElementDisplayedWithScroll(CTA_SECTION);
    }

    public boolean isFooterDisplayed() {
        return isElementDisplayedWithScroll(FOOTER);
    }
}