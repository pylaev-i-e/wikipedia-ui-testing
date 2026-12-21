package wikipedia.tests.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import wikipedia.pages.mobile.WikipediaArticlePage;
import wikipedia.pages.mobile.WikipediaHomePage;
import wikipedia.pages.mobile.WikipediaSearchPage;
import wikipedia.utils.Config;
import wikipedia.utils.Diagnostics;
import wikipedia.utils.Drivers;

import java.net.MalformedURLException;

import static org.testng.Assert.*;

public class WikipediaMobileTest {
    private AndroidDriver driver;
    private WikipediaHomePage home;

    @BeforeClass(alwaysRun = true)
    public void startSession() throws MalformedURLException {
        driver = Drivers.createAndroidDriver();
    }

    @BeforeMethod(groups = "mobile")
    public void setUp() {
        // Перезапускаем Wikipedia в той же сессии Appium.
        String appId = Config.get("mobile.package");
        driver.terminateApp(appId);
        driver.activateApp(appId);
        home = new WikipediaHomePage(driver);
        home.prepare();
    }

    @AfterMethod(alwaysRun = true)
    public void saveDiagnostics(ITestResult result) {
        Diagnostics.saveFailure(driver, result);
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }

    @Test(groups = "mobile", description = "Главный экран и переход к поиску")
    public void homeScreen() {
        WikipediaSearchPage search = home.openSearch();
        assertTrue(search.isInputEnabled(), "Поле ввода заблокировано");
    }

    @DataProvider
    public Object[] queries() {
        return new Object[]{"Software testing", "Software"};
    }

    @Test(groups = "mobile", dataProvider = "queries", description = "Поиск статьи по ключевому слову")
    public void searchArticle(String query) {
        WikipediaSearchPage search = home.openSearch();
        search.search(query);
        assertTrue(search.isResultEnabled(query), "Результат недоступен: " + query);
    }

    @Test(groups = "mobile", description = "Открытие статьи и проверка её заголовка")
    public void openArticle() {
        String title = "Software";
        WikipediaSearchPage search = home.openSearch();
        search.search(title);
        WikipediaArticlePage article = search.openResult(title);
        assertEquals(article.title(), title);
    }

    @Test(groups = "mobile", description = "Результаты обновляются при изменении поискового запроса")
    public void updateSearchQuery() {
        WikipediaSearchPage search = home.openSearch();
        search.search("Software testing");
        assertTrue(search.isResultEnabled("Software testing"), "Результат Software testing недоступен");

        search.search("Software");
        assertTrue(search.isResultEnabled("Software"), "Результат Software недоступен");
    }
}
