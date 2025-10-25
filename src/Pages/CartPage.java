package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class CartPage {
    private final WebDriver driver;

    private final String GO_TO_CART = "[data-qa-id='layout-header-go-to-cart']";
    private final String SHOPPING_BAG = "[data-qa-action='shop-navigation-link-Shopping_bag']";
    private final String ERROR_MESSAGE_FOR_NUM_OF_ITEMS = "Number of items in cart does not match expected value!";
    private final String ERROR_MESSAGE_FOR_TOTAL_AMOUNT = "Total amount in cart is Higher than the expected amount!";

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    /**
     *
     * @param expectedItemsInCart - number of products in the cart
     */
    public void verifyNumOfItemsInCart(int expectedItemsInCart) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(GO_TO_CART)));
        driver.findElement(By.cssSelector(GO_TO_CART)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(SHOPPING_BAG)));
        String shoppingCart = driver.findElement(By.cssSelector(SHOPPING_BAG)).getText();
        int actualItemsInCart = Integer.parseInt(shoppingCart.replaceAll("[^0-9]", ""));
        Assert.assertEquals(actualItemsInCart, expectedItemsInCart, ERROR_MESSAGE_FOR_NUM_OF_ITEMS);
    }

    public void verifyTotalAmountInCart(int expectedAmount) {
        String totalAmount = driver.findElement(By.cssSelector("[data-qa-qualifier='totals-total-amount']")).getText();
        String actualNumericString = totalAmount.replaceAll("[^0-9]", "");
        int actualTotalAmount = Integer.parseInt(actualNumericString) / 100;
        Assert.assertTrue(actualTotalAmount <= expectedAmount, ERROR_MESSAGE_FOR_TOTAL_AMOUNT);
    }
}