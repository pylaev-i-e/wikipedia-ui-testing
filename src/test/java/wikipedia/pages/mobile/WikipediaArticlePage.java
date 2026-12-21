package wikipedia.pages.mobile;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import wikipedia.utils.MobileWait;

public class WikipediaArticlePage {
    private static final By WEB_VIEW = AppiumBy.className("android.webkit.WebView");
    // У заголовка нет своего resource-id. В XML он расположен перед описанием статьи.
    private static final By TITLE = By.xpath(
            "//*[@resource-id='pcs-edit-section-title-description']/preceding-sibling::android.widget.TextView[1]");

    private final MobileWait wait;

    public WikipediaArticlePage(AndroidDriver driver) {
        wait = new MobileWait(driver);
    }

    public String title() {
        wait.until("Статья не загрузилась", ExpectedConditions.visibilityOfElementLocated(WEB_VIEW));
        WebElement title = wait.until("Не появился заголовок статьи", driver -> {
            WebElement element = driver.findElement(TITLE);
            return element.isDisplayed() && !element.getText().isBlank() ? element : null;
        });
        return title.getText();
    }
}
