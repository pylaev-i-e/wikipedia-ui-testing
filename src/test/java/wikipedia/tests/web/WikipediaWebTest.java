package wikipedia.tests.web;

import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import wikipedia.pages.web.WikipediaContentPage;
import wikipedia.pages.web.WikipediaPortalPage;
import wikipedia.utils.Diagnostics;
import wikipedia.utils.Drivers;

import static org.testng.Assert.*;

public class WikipediaWebTest {
    private WebDriver driver;
    private WikipediaPortalPage portal;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        driver = Drivers.createChromeDriver();
        portal = new WikipediaPortalPage(driver);
        portal.open();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        try {
            Diagnostics.saveFailure(driver, result);
        } finally {
            if (driver != null) {
                driver.quit();
                driver = null;
            }
        }
    }

    @Test(groups = "web", description = "Главная страница Wikipedia отображает поиск и языковые ссылки")
    public void portalDisplaysSearchAndLanguages() {
        assertTrue(portal.title().contains("Wikipedia"), "Некорректный заголовок страницы");
        portal.waitForSearch();
        portal.waitForLanguageLinks();
    }

    @Test(groups = "web", description = "Переход в англоязычную Wikipedia")
    public void languageNavigation() {
        WikipediaContentPage page = portal.openEnglishWikipedia();
        assertEquals(page.host(), "en.wikipedia.org");
        assertEquals(page.path(), "/wiki/Main_Page");
    }

    @DataProvider
    public Object[] queries() {
        return new Object[]{"Software testing", "Software"};
    }

    @Test(groups = "web", dataProvider = "queries", description = "Поиск статьи и проверка её заголовка")
    public void searchArticle(String query) {
        WikipediaContentPage article = portal.search("en", query);
        assertEquals(article.heading(), query);
        assertEquals(article.host(), "en.wikipedia.org");
    }

    @Test(groups = "web", description = "Поиск статьи на выбранном языке")
    public void searchInGerman() {
        WikipediaContentPage article = portal.search("de", "Berlin");
        assertEquals(article.heading(), "Berlin");
        assertEquals(article.host(), "de.wikipedia.org");
    }

    @Test(groups = "web", description = "Переход к разделу статьи через оглавление")
    public void articleNavigation() {
        WikipediaContentPage article = portal.search("en", "Software");
        assertEquals(article.heading(), "Software");
        article.openHistorySection();
        assertEquals(article.sectionHeading(), "History");
    }
}
