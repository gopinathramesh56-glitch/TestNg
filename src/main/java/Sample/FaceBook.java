package Sample;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import java.time.Duration;

public class FaceBook {

    ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    @Parameters({"username", "password", "browser"})
    @Test
    public void openFB(String username, String password, String browser) {

        WebDriver localDriver;

        switch (browser.toLowerCase()) {

            case "chrome":
                localDriver = new ChromeDriver();
                break;

            case "edge":
                localDriver = new EdgeDriver();
                break;

            default:
                throw new RuntimeException("Browser not supported: " + browser);
        }

        driver.set(localDriver);

        driver.get().manage().window().maximize();
        driver.get().get("https://parabank.parasoft.com/parabank/index.htm");

        // ✅ WAIT (THIS FIXES FAILURE)
        WebDriverWait wait = new WebDriverWait(driver.get(), Duration.ofSeconds(10));

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")))
                .sendKeys(username);

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("password")))
                .sendKeys(password);

        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@value='Log In']")))
                .click();

        driver.get().quit();
    }
}
