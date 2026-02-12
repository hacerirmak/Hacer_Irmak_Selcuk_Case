package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class JobsPage extends BasePage {

    private static final By LOCATION_DROPDOWN = By.cssSelector("select#filter-by-location");
    private static final By DEPARTMENT_DROPDOWN = By.cssSelector("select#filter-by-department");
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
        waitForJobListUpdate();
    }

    public void filterByDepartment(String department) {
        Select select = new Select(findVisibleElement(DEPARTMENT_DROPDOWN));
        select.selectByVisibleText(department);
        waitForJobListUpdate();
    }

    private void waitForJobListUpdate() {
        try {
            Thread.sleep(3500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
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

    public List<Map<String, String>> getAllJobDetails() {
        int count = getJobCount();
        List<Map<String, String>> jobs = new ArrayList<>();

        for (int i = 0; i < count; i++) {
            WebElement card = findFreshCard(JOB_CARDS, i);

            Map<String, String> job = new HashMap<>();
            job.put("position", findFreshElement(JOB_CARDS, i, JOB_TITLE).getAttribute("textContent").trim());
            job.put("department", findFreshElement(JOB_CARDS, i, JOB_DEPARTMENT).getAttribute("textContent").trim());
            job.put("location", findFreshElement(JOB_CARDS, i, JOB_LOCATION).getAttribute("textContent").trim());
            jobs.add(job);
        }
        return jobs;
    }

    public void clickFirstViewRoleButton() {
        WebElement viewRoleBtn = findFreshElement(JOB_CARDS, 0, VIEW_ROLE_BUTTON);
        wait.until(ExpectedConditions.elementToBeClickable(viewRoleBtn));
        viewRoleBtn.click();
    }

    public boolean isJobListDisplayed() {
        return isElementDisplayed(JOB_LIST_CONTAINER);
    }
}
