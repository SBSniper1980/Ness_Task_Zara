package Tests;

import Pages.BasePage;
import Pages.CartPage;
import Pages.HomePage;
import Pages.ProductsPage;
import org.testng.annotations.Test;

public class AddUpToFiveProductsToCart extends BasePage {
    HomePage homePage = new HomePage(driver);
    ProductsPage productsPage = new ProductsPage(driver);
    CartPage cartPage = new CartPage(driver);

    private final String EMAIL_STRING = "shlomi.boruchov@gmail.com";
    private final String SELECTED_CATEGORY = "Shoes";
    private final String MAX_PRICE = "₪ 230.00";
    private final Integer MAX_NUM_OF_ITEMS = 5;


    @Test
    public void testLogin() throws InterruptedException {
        openURL();
        homePage.login(EMAIL_STRING);
        homePage.clickSearch();
        productsPage.filterProductByCategory(SELECTED_CATEGORY);
        productsPage.addProductToCartByMaxPrice(MAX_PRICE, MAX_NUM_OF_ITEMS);
        cartPage.verifyNumOfItemsInCart(5);
        cartPage.verifyTotalAmountInCart((5 * 230));
        quitDriver();
    }
}