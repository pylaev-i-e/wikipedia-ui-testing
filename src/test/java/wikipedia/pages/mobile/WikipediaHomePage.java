package wikipedia.pages.mobile;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import wikipedia.utils.MobileWait;

import java.time.Duration;

public class WikipediaHomePage {
    private static final By SKIP_ONBOARDING = AppiumBy.id("org.wikipedia:id/fragment_onboarding_skip_button");
    private static final By SEARCH = AppiumBy.id("org.wikipedia:id/search_container");
    private static final By EXPLORE = AppiumBy.id("org.wikipedia:id/nav_tab_explore");

    private final AndroidDriver driver;
    private final MobileWait wait;

    public WikipediaHomePage(AndroidDriver driver) {
        this.driver = driver;
        wait = new MobileWait(driver);
    }

    public void prepare() {
        // При первом запуске загрузка приложения может занять больше времени.
        MobileWait startupWait = new MobileWait(driver, Duration.ofSeconds(75));
        startupWait.until("Не открылся главный экран Wikipedia", d -> {
            for (WebElement button : d.findElements(SKIP_ONBOARDING)) {
                if (button.isDisplayed() && button.isEnabled()) {
                    button.click();
                    return null;
                }
            }
            for (WebElement search : d.findElements(SEARCH)) {
                if (search.isDisplayed()) {
                    return search;
                }
            }
            for (WebElement explore : d.findElements(EXPLORE)) {
                if (explore.isDisplayed() && explore.isEnabled() && !explore.isSelected()) {
                    explore.click();
                    break;
                }
            }
            return null;
        });
    }

    public WikipediaSearchPage openSearch() {
        wait.until("Поиск недоступен", ExpectedConditions.elementToBeClickable(SEARCH)).click();
        return new WikipediaSearchPage(driver);
    }
}
