package wikipedia.pages.mobile;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import wikipedia.utils.MobileWait;

public class WikipediaSearchPage {
    private static final By INPUT = AppiumBy.id("org.wikipedia:id/search_src_text");
    private static final By RESULT_TITLE = AppiumBy.id("org.wikipedia:id/page_list_item_title");

    private final AndroidDriver driver;
    private final MobileWait wait;

    public WikipediaSearchPage(AndroidDriver driver) {
        this.driver = driver;
        wait = new MobileWait(driver);
    }

    public boolean isInputEnabled() {
        return wait.until("Поле поиска не появилось", ExpectedConditions.visibilityOfElementLocated(INPUT))
                .isEnabled();
    }

    public void search(String query) {
        WebElement input = wait.until("Поиск недоступен", ExpectedConditions.elementToBeClickable(INPUT));
        input.clear();
        input.sendKeys(query);
    }

    public boolean isResultEnabled(String title) {
        return findResult(title).isEnabled();
    }

    public WikipediaArticlePage openResult(String title) {
        findResult(title).click();
        return new WikipediaArticlePage(driver);
    }

    private WebElement findResult(String title) {
        // Пока обновляется выдача, на экране могут оставаться результаты прошлого запроса.
        return wait.until("Статья не найдена: " + title, d -> {
            for (WebElement result : d.findElements(RESULT_TITLE)) {
                if (result.isDisplayed() && title.equals(result.getText())) {
                    return result;
                }
            }
            return null;
        });
    }
}
