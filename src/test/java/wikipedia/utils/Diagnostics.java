package wikipedia.utils;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.Reporter;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class Diagnostics {
    private Diagnostics() {
    }

    public static void saveFailure(WebDriver driver, ITestResult result) {
        if (driver == null || result.isSuccess()) {
            return;
        }

        String name = result.getTestClass().getRealClass().getSimpleName() + "-"
                + result.getMethod().getMethodName() + "-" + System.nanoTime();
        Path directory = Path.of("target", "diagnostics");
        try {
            Files.createDirectories(directory);
            Files.write(directory.resolve(name + ".png"),
                    ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES));
        } catch (IOException | RuntimeException e) {
            Reporter.log("Не удалось сохранить снимок экрана: " + e.getMessage(), true);
        }
        try {
            String extension = driver instanceof AndroidDriver ? ".xml" : ".html";
            Files.writeString(directory.resolve(name + extension), driver.getPageSource());
        } catch (IOException | RuntimeException e) {
            Reporter.log("Не удалось сохранить исходный код страницы: " + e.getMessage(), true);
        }
    }
}
