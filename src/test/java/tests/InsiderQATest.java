package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import pages.*;

import java.time.Duration;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class InsiderQATest {

    private WebDriver driver;
    private HomePage homePage;
    private QACareersPage qaCareersPage;
    private JobsPage jobsPage;
    private LeverApplicationPage leverPage;

    @BeforeEach
    void setUp() {
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");

        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        homePage = new HomePage(driver);
        qaCareersPage = new QACareersPage(driver);
        jobsPage = new JobsPage(driver);
        leverPage = new LeverApplicationPage(driver);
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    @DisplayName("Insider QA Job Listesi - Tam E2E Akış Testi")
    void testInsiderQAJobsCompleteFlow() {

        // ADIM 1: Ana sayfayı aç ve tüm blokları doğrula
        System.out.println("1. Insider One ana sayfası açılıyor...");
        homePage.open();

        assertTrue(homePage.isHomePageLoaded(), "Ana sayfa URL'si 'insiderone.com' içermiyor");
        assertTrue(homePage.isNavbarDisplayed(), "Navigasyon çubuğu görüntülenmiyor");
        assertTrue(homePage.isLogoDisplayed(), "Logo görüntülenmiyor");
        assertTrue(homePage.isHeroSectionDisplayed(), "Hero bölümü görüntülenmiyor");
        assertTrue(homePage.isSocialProofSectionDisplayed(), "Social proof bölümü görüntülenmiyor");
        assertTrue(homePage.isCoreDifferentiatorsSectionDisplayed(), "Core differentiators bölümü görüntülenmiyor");
        assertTrue(homePage.isCapabilitiesSectionDisplayed(), "Capabilities bölümü görüntülenmiyor");
        assertTrue(homePage.isAiSectionDisplayed(), "AI bölümü görüntülenmiyor");
        assertTrue(homePage.isChannelsSectionDisplayed(), "Channels bölümü görüntülenmiyor");
        assertTrue(homePage.isCaseStudySectionDisplayed(), "Case study bölümü görüntülenmiyor");
        assertTrue(homePage.isAnalystSectionDisplayed(), "Analyst bölümü görüntülenmiyor");
        assertTrue(homePage.isIntegrationsSectionDisplayed(), "Integrations bölümü görüntülenmiyor");
        assertTrue(homePage.isResourcesSectionDisplayed(), "Resources bölümü görüntülenmiyor");
        assertTrue(homePage.isCtaSectionDisplayed(), "CTA bölümü görüntülenmiyor");
        assertTrue(homePage.isFooterDisplayed(), "Footer görüntülenmiyor");
        System.out.println("✓ Adım 1 Başarılı: Ana sayfa ve tüm bloklar yüklendi\\n");

        // ADIM 2: QA Kariyer sayfasına git
        System.out.println("2. QA Kariyer sayfasına gidiliyor...");
        qaCareersPage.open();
        assertTrue(qaCareersPage.isQaCareersPageLoaded(), "QA kariyer sayfası yüklenmedi");

        // ADIM 3: "See all QA jobs" butonuna tıkla
        System.out.println("3. 'See all QA jobs' butonuna tıklanıyor...");
        qaCareersPage.clickSeeAllQaJobs();
        System.out.println("✓ Adım 2-3 Başarılı\\n");

        // ADIM 4: Filtreleri uygula
        System.out.println("4. Filtreler uygulanıyor...");
        jobsPage.waitForPageToLoad();
        jobsPage.filterByLocation("Istanbul, Turkiye");
        jobsPage.filterByDepartment("Quality Assurance");

        assertEquals("Istanbul, Turkiye", jobsPage.getSelectedLocation(),
                "Lokasyon filtresi doğru ayarlanmadı");
        assertEquals("Quality Assurance", jobsPage.getSelectedDepartment(),
                "Departman filtresi doğru ayarlanmadı");

        assertTrue(jobsPage.isJobListDisplayed(), "İş listesi görüntülenmiyor");

        int jobCount = jobsPage.getJobCount();
        assertTrue(jobCount > 0, "Filtrelere uygun iş ilanı bulunamadı!");
        System.out.println("✓ Adım 4 Başarılı: " + jobCount + " iş ilanı bulundu\\n");

        // ADIM 5: Her işin alanlarını doğrula
        System.out.println("5. İş ilanları doğrulanıyor...");
        List<Map<String, String>> jobs = jobsPage.getAllJobDetails();

        for (int i = 0; i < jobs.size(); i++) {
            Map<String, String> job = jobs.get(i);
            String position = job.get("position");
            String department = job.get("department");
            String location = job.get("location");

            assertTrue(position.contains("Quality Assurance") || position.contains("QA"),
                    String.format("İş #%d pozisyonu '%s' QA içermiyor", i + 1, position));
            assertEquals("Quality Assurance", department,
                    String.format("İş #%d departmanı '%s'", i + 1, department));
            assertTrue(location.contains("Istanbul") && location.contains("Turki"),
                    String.format("İş #%d lokasyonu '%s'", i + 1, location));

            System.out.println("  ✓ İş #" + (i + 1) + ": " + position + " | " + department + " | " + location);
        }
        System.out.println("✓ Adım 5 Başarılı\\n");

        // ADIM 6: View Role tıkla ve Lever doğrula
        System.out.println("6. 'View Role' butonuna tıklanıyor...");
        jobsPage.clickFirstViewRoleButton();

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        leverPage.switchToNewTab();
        leverPage.waitForPageToLoad();

        assertTrue(leverPage.isLeverPage(),
                "Lever sayfasına yönlendirme başarısız oldu! URL: " + leverPage.getCurrentUrl());
        assertTrue(leverPage.isApplyButtonDisplayed(),
                "'Apply for this job' butonu görüntülenmiyor");

        System.out.println("✓ Adım 6 Başarılı: Lever sayfası doğrulandı");
        System.out.println("  URL: " + leverPage.getCurrentUrl());
        System.out.println("\\n===== TÜM TESTLER BAŞARIYLA TAMAMLANDI =====");
    }

}