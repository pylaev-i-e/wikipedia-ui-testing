package wikipedia.utils;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MobileWait {
    private static final By CLOSE_GAMES = AppiumBy.id("org.wikipedia:id/closeButton");
    private static final By GOT_IT = AppiumBy.androidUIAutomator("new UiSelector().text(\"Got it\")");

    private final WebDriverWait wait;

    public MobileWait(WebDriver driver) {
        this(driver, Config.timeout("mobile.timeout.seconds"));
    }

    public MobileWait(WebDriver driver, Duration timeout) {
        wait = new WebDriverWait(driver, timeout);
        wait.ignoring(StaleElementReferenceException.class);
    }

    public WebElement until(String message, ExpectedCondition<WebElement> condition) {
        return wait.withMessage(message).until(driver -> {
            try {
                // Wikipedia Games может перекрыть поиск даже после загрузки главного экрана.
                if (closeIfVisible(driver, CLOSE_GAMES) || closeIfVisible(driver, GOT_IT)) {
                    // После закрытия окна повторно проверяем условие ожидания.
                    return null;
                }
                return condition.apply(driver);
            } catch (WebDriverException e) {
                // При смене экрана дерево элементов может быть временно недоступно.
                if (e.getMessage() != null && e.getMessage().contains("root AccessibilityNodeInfo")) {
                    return null;
                }
                throw e;
            }
        });
    }

    private boolean closeIfVisible(WebDriver driver, By locator) {
        for (WebElement element : driver.findElements(locator)) {
            if (element.isDisplayed() && element.isEnabled()) {
                element.click();
                return true;
            }
        }
        return false;
    }
}
