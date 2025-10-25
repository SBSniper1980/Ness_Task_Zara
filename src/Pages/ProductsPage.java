package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class ProductsPage {

    private final WebDriver driver;
    private final String CATEGORY_FIELD_LOCATOR = "search-home-form-combo-input";
    private final String PRODUCT_LIST_AREA = "[data-qa-id='price-container-current']";
    private final String PRODUCT_PRICE = "[data-qa-qualifier='price-amount-current']";
    private final String ADD_TO_CART_BTN = "[data-qa-action='product-grid-open-size-selector']";
    private final String SELECT_SIZE = "[data-qa-qualifier='size-selector-sizes-size-label']";

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
    }

    /**
     * this method is searching for a requested product category
     *
     * @param category - product category to search
     */
    public void filterProductByCategory(String category) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id(CATEGORY_FIELD_LOCATOR)));
        WebElement categoryField = driver.findElement(By.id(CATEGORY_FIELD_LOCATOR));
        categoryField.sendKeys(category, Keys.ENTER);
    }

    /**
     * this method will add products to cart based on maxPrice and maxItems
     *
     * @param maxPrice - maximum product price to add to cart
     * @param maxItems - maximum items to add to cart
     */
    public void addProductToCartByMaxPrice(String maxPrice, int maxItems) throws InterruptedException {
        int addedCount = 0; // Counter for added items
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(ADD_TO_CART_BTN)));
        List<WebElement> products = driver.findElements(By.cssSelector(PRODUCT_LIST_AREA));
        for (int i = 0; i < products.size(); i++) {
            wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(ADD_TO_CART_BTN)));
            if (addedCount >= maxItems) {
                break;
            }
            wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(ADD_TO_CART_BTN)));
            products = driver.findElements(By.cssSelector(PRODUCT_LIST_AREA));
            // get one element
            WebElement product = products.get(i);
            // get the price of current element
            String price = product.findElement(By.cssSelector(PRODUCT_PRICE)).getText();
            String normalizedPrice = price.replaceAll("[^0-9,.]", "");
            String normalizedMaxPrice = maxPrice.replaceAll("[^0-9,.]", "");
            double priceValue = Double.parseDouble(normalizedPrice);
            double limitPriceValue = Double.parseDouble(normalizedMaxPrice);
            if (priceValue <= limitPriceValue) {
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(ADD_TO_CART_BTN)));
                driver.findElements(By.cssSelector(ADD_TO_CART_BTN)).get(i).click();
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(SELECT_SIZE)));
                List<WebElement> sizes = driver.findElements(By.cssSelector(SELECT_SIZE));
                WebElement selectedSize = sizes.get(6);
                selectedSize.click();
                addedCount++;
                Thread.sleep(5000);            // wait until the popup is closed
                Actions actions = new Actions(driver);
                actions.sendKeys(org.openqa.selenium.Keys.ESCAPE).perform();
            }
        }
    }
}
