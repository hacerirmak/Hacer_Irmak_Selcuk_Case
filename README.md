# Insider QA Automation

Insider One kariyer sayfasındaki QA iş ilanlarını uçtan uca (E2E) test eden Selenium otomasyon projesidir.

## Teknolojiler

| Teknoloji | Versiyon |
|-----------|----------|
| Java | 17 |
| Selenium | 4.27.0 |
| JUnit 5 | 5.11.3 |
| WebDriverManager | 5.9.2 |
| Maven | 3.x |
| Browser | Chrome |

## Proje Yapisi

```
src/
├── main/java/pages/
│   ├── BasePage.java              # Tum sayfalarin miras aldigi temel sinif
│   ├── HomePage.java              # insiderone.com ana sayfa
│   ├── QACareersPage.java         # Kariyer / Quality Assurance sayfasi
│   ├── JobsPage.java              # Acik pozisyonlar ve filtreleme sayfasi
│   └── LeverApplicationPage.java  # Lever is basvuru sayfasi
└── test/java/tests/
    └── InsiderQATest.java         # E2E test sinifi
```

## Test Akisi

Test 6 adimdan olusur:

| Adim | Aciklama |
|------|----------|
| 1 | **Ana sayfa dogrulama** - insiderone.com acilir, navbar, hero, social proof, capabilities, AI, channels, case study, analyst, integrations, resources, CTA ve footer bolumlerinin gorunurlugu dogrulanir |
| 2 | **QA Kariyer sayfasina git** - `/careers/quality-assurance/` sayfasi acilir |
| 3 | **"See all QA jobs" tikla** - Acik pozisyonlar sayfasina yonlendirilir |
| 4 | **Filtre uygula** - Lokasyon: "Istanbul, Turkiye", Departman: "Quality Assurance" secilir ve is listesinin goruntulendigi dogrulanir |
| 5 | **Is ilanlarini dogrula** - Her ilanin pozisyon adi (QA icermeli), departmani (Quality Assurance) ve lokasyonu (Istanbul, Turkiye) kontrol edilir |
| 6 | **View Role & Lever dogrulama** - Ilk ilandaki "View Role" butonuna tiklanir, yeni sekmede `jobs.lever.co` sayfasinin acildigi ve "Apply for this job" butonunun goruntulendigi dogrulanir |

## Page Object Model

Proje **Page Object Model (POM)** tasarim desenini kullanir:

- **BasePage** - Ortak islevler: element bulma, scroll, cookie kabul, sayfa yukleme bekleme
- **HomePage** - Ana sayfa bolum dogrulamalari
- **QACareersPage** - QA kariyer sayfasi ve "See all QA jobs" butonu
- **JobsPage** - Filtreler, is karti okuma, "View Role" butonu
- **LeverApplicationPage** - Lever sayfasi dogrulama ve basvuru butonu kontrolu

## Kurulum

### Gereksinimler

- Java 17+
- Maven 3.x
- Google Chrome tarayicisi

### Calistirma

```bash
# Tum testleri calistir
mvn test

# Belirli bir test sinifini calistir
mvn test -Dtest=InsiderQATest
```

## Notlar

- WebDriverManager, Chrome surucu uyumluluğunu otomatik yonetir
- Cookie banner'i otomatik olarak kabul edilir (`Accept All`)
- Scroll-tetiklemeli animasyonlu bolumlerde `Thread.sleep` ile bekleme yapilir
- Is karti metinleri `getAttribute("textContent")` ile alinir (gorunurluk sorunlarini onlemek icin)
