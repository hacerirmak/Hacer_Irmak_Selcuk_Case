package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public abstract class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;

    private static final By COOKIE_DECLINE_BUTTON = By.cssSelector(
            "button[class*='decline'], a[aria-label='decline']"
    );

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    protected void navigateTo(String url) {
        driver.get(url);
    }

    protected WebElement findElement(By locator) {
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    protected WebElement findVisibleElement(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected List<WebElement> findElements(By locator) {
        wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        return driver.findElements(locator);
    }

    protected void clickElement(By locator) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
        element.click();
    }

    protected String getText(By locator) {
        return findVisibleElement(locator).getText().trim();
    }

    protected boolean isElementDisplayed(By locator) {
        try {
            return findVisibleElement(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Scroll-tetiklemeli animasyonlu bölümler için:
     * Önce elemana scroll eder, animasyonun tamamlanmasını bekler,
     * sonra görünürlüğü kontrol eder.
     */
    protected boolean isElementDisplayedWithScroll(By locator) {
        try {
            WebElement element = findElement(locator);
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", element
            );
            // Scroll animasyonunun ve fade-in'in tamamlanmasını bekle
            Thread.sleep(1000);
            return element.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    protected WebElement scrollToElement(By locator) {
        WebElement element = findElement(locator);
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", element
        );
        return element;
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public String getPageTitle() {
        return driver.getTitle();
    }

    public void switchToNewTab() {
        List<String> windows = List.copyOf(driver.getWindowHandles());
        driver.switchTo().window(windows.get(windows.size() - 1));
    }

    public void acceptOrDeclineCookies() {
        try {
            WebElement declineBtn = new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.elementToBeClickable(COOKIE_DECLINE_BUTTON));
            declineBtn.click();
        } catch (Exception e) {
            // Cookie banner yok veya zaten kapatılmış
        }
    }

    public void waitForPageLoad() {
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(
                d -> ((JavascriptExecutor) d)
                        .executeScript("return document.readyState").equals("complete")
        );
    }
}