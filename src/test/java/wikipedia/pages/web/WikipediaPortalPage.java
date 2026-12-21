package wikipedia.pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import wikipedia.utils.Config;

public class WikipediaPortalPage {
    private static final By SEARCH_INPUT = By.id("searchInput");
    private static final By SEARCH_LANGUAGE = By.id("searchLanguage");
    private static final By SEARCH_BUTTON = By.cssSelector("#search-form button[type='submit']");
    private static final By ENGLISH_LINK = By.id("js-link-box-en");
    private static final By RUSSIAN_LINK = By.id("js-link-box-ru");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public WikipediaPortalPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Config.timeout("web.timeout.seconds"));
    }

    public void open() {
        driver.get(Config.get("web.url"));
    }

    public String title() {
        return driver.getTitle();
    }

    public void waitForSearch() {
        wait.until(ExpectedConditions.elementToBeClickable(SEARCH_INPUT));
        wait.until(ExpectedConditions.elementToBeClickable(SEARCH_BUTTON));
    }

    public void waitForLanguageLinks() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(ENGLISH_LINK));
        wait.until(ExpectedConditions.visibilityOfElementLocated(RUSSIAN_LINK));
    }

    public WikipediaContentPage openEnglishWikipedia() {
        wait.until(ExpectedConditions.elementToBeClickable(ENGLISH_LINK)).click();
        wait.until(ExpectedConditions.urlContains("en.wikipedia.org/"));
        return new WikipediaContentPage(driver);
    }

    public WikipediaContentPage search(String language, String query) {
        WebElement languageSelect = wait.until(ExpectedConditions.presenceOfElementLocated(SEARCH_LANGUAGE));
        new Select(languageSelect).selectByValue(language);

        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(SEARCH_INPUT));
        input.clear();
        input.sendKeys(query);
        wait.until(ExpectedConditions.elementToBeClickable(SEARCH_BUTTON)).click();
        return new WikipediaContentPage(driver);
    }
}
