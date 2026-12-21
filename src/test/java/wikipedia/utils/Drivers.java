package wikipedia.utils;

import io.appium.java_client.Setting;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.net.URI;
import java.net.MalformedURLException;
import java.time.Duration;

public final class Drivers {
    private Drivers() {
    }

    public static ChromeDriver createChromeDriver() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--window-size=1440,1000");
        if (Boolean.parseBoolean(Config.get("web.headless"))) {
            options.addArguments("--headless=new");
        }
        ChromeDriver driver = new ChromeDriver(options);
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(45));
        return driver;
    }

    public static AndroidDriver createAndroidDriver() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options()
                .setDeviceName(Config.get("mobile.device"))
                .setAppPackage(Config.get("mobile.package"))
                .setAppActivity(Config.get("mobile.activity"))
                .setAppWaitActivity("org.wikipedia.*")
                .setUiautomator2ServerLaunchTimeout(Duration.ofSeconds(90))
                .setAutoGrantPermissions(true)
                .setNoReset(false)
                .setLanguage(Config.get("mobile.language"))
                .setLocale(Config.get("mobile.locale"));
        String udid = Config.get("mobile.udid");
        if (!udid.isEmpty()) {
            options.setUdid(udid);
        }
        AndroidDriver driver = new AndroidDriver(URI.create(Config.get("mobile.url")).toURL(), options);
        // Ограничиваем ожидание UiAutomator2, чтобы анимации не задерживали поиск.
        driver.setSetting(Setting.WAIT_FOR_IDLE_TIMEOUT, 1000);
        return driver;
    }
}
