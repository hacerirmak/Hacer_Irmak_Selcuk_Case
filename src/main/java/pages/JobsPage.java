package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Open Positions / İş Listesi sayfası Page Object.
 */
public class JobsPage extends BasePage {

    // --- Filtre Elementleri ---
    private static final By LOCATION_DROPDOWN = By.cssSelector("select#filter-by-location");
    private static final By DEPARTMENT_DROPDOWN = By.cssSelector("select#filter-by-department");

    // --- İş Kartı Elementleri ---
    private static final By JOB_LIST_CONTAINER = By.cssSelector("div#jobs-list");
    private static final By JOB_CARDS = By.cssSelector("div.position-list-item");
    private static final By JOB_TITLE = By.cssSelector("p.position-title");
    private static final By JOB_DEPARTMENT = By.cssSelector("span.position-department");
    private static final By JOB_LOCATION = By.cssSelector("div.position-location");
    private static final By VIEW_ROLE_BUTTON = By.cssSelector("a.btn");

    public JobsPage(WebDriver driver) {
        super(driver);
    }

    public void waitForPageToLoad() {
        waitForPageLoad();
        acceptCookies();
        findVisibleElement(LOCATION_DROPDOWN);
    }

    public void filterByLocation(String location) {
        Select select = new Select(findVisibleElement(LOCATION_DROPDOWN));
        select.selectByVisibleText(location);
    }

    public void filterByDepartment(String department) {
        Select select = new Select(findVisibleElement(DEPARTMENT_DROPDOWN));
        select.selectByVisibleText(department);
    }

    public String getSelectedLocation() {
        Select select = new Select(findVisibleElement(LOCATION_DROPDOWN));
        return select.getFirstSelectedOption().getText().trim();
    }

    public String getSelectedDepartment() {
        Select select = new Select(findVisibleElement(DEPARTMENT_DROPDOWN));
        return select.getFirstSelectedOption().getText().trim();
    }

    public List<WebElement> getJobCards() {
        return findElements(JOB_CARDS);
    }

    public int getJobCount() {
        return getJobCards().size();
    }

    /**
     * Görünür her iş kartından position, department ve location bilgilerini çeker.
     *
     * @return her biri "position", "department", "location" key'leri içeren Map listesi
     */
    public List<Map<String, String>> getAllJobDetails() {
        List<WebElement> cards = getJobCards();
        List<Map<String, String>> jobs = new ArrayList<>();

        for (WebElement card : cards) {
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", card
            );
            Map<String, String> job = new HashMap<>();
            job.put("position", card.findElement(JOB_TITLE).getAttribute("textContent").trim());
            job.put("department", card.findElement(JOB_DEPARTMENT).getAttribute("textContent").trim());
            job.put("location", card.findElement(JOB_LOCATION).getAttribute("textContent").trim());
            jobs.add(job);
        }
        return jobs;
    }

    /**
     * İlk iş kartındaki "View Role" butonuna tıklar.
     */
    public void clickFirstViewRoleButton() {
        List<WebElement> cards = getJobCards();
        WebElement firstCard = cards.get(0);
        WebElement viewRoleBtn = firstCard.findElement(VIEW_ROLE_BUTTON);

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", viewRoleBtn
        );
        viewRoleBtn.click();
    }

    public boolean isJobListDisplayed() {
        return isElementDisplayed(JOB_LIST_CONTAINER);
    }
}
