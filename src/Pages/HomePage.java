package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {
    private final WebDriver driver;
    private final By LOGON_LOCATOR = By.cssSelector("[data-qa-id='layout-header-user-logon']");
    private final By EMAIL_LOCATOR = By.cssSelector("[data-qa-input-qualifier='logonId']");
    private final By SUBMIT_LOCATOR = By.cssSelector("[data-qa-id='logon-form-submit']");
    private final By SEARCH_LOCATOR = By.cssSelector("[data-qa-id='header-search-text-link']");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    /**
     * this method will perform login based on the provided username
     *
     * @param userName - email of the user
     */
    public void login(String userName) {
        driver.findElement(LOGON_LOCATOR).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement emailField = wait.until(ExpectedConditions.visibilityOfElementLocated(EMAIL_LOCATOR));
        emailField.sendKeys(userName);
        driver.findElement(SUBMIT_LOCATOR).click();
    }


    /**
     * this method will click the search button
     */
    public void clickSearch() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60)); // waiting for the code sent by email
        WebElement searchField = wait.until(ExpectedConditions.visibilityOfElementLocated(SEARCH_LOCATOR));
        searchField.click();
    }
}