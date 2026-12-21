package wikipedia.pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import wikipedia.utils.Config;

import java.net.URI;

public class WikipediaContentPage {
    private static final By TITLE = By.id("firstHeading");
    private static final By CONTENT = By.id("mw-content-text");
    private static final By HISTORY_LINK = By.cssSelector("#vector-toc a[href='#History']");
    private static final By HISTORY_HEADING = By.id("History");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public WikipediaContentPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Config.timeout("web.timeout.seconds"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(CONTENT));
    }

    public String heading() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(TITLE)).getText();
    }

    public String host() {
        return URI.create(driver.getCurrentUrl()).getHost();
    }

    public String path() {
        return URI.create(driver.getCurrentUrl()).getPath();
    }

    public void openHistorySection() {
        wait.until(ExpectedConditions.elementToBeClickable(HISTORY_LINK)).click();
        wait.until(ExpectedConditions.urlContains("#History"));
    }

    public String sectionHeading() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(HISTORY_HEADING)).getText();
    }
}
