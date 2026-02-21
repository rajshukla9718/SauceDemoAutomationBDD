package pages;

import org.openqa.selenium.By;

public class CartPage extends BasePage {

    private By cartIcon = By.className("shopping_cart_link");
    private By checkoutBtn = By.id("checkout");

    public void goToCart() {
        click(cartIcon);

        // Wait until cart page loads
        isVisible(checkoutBtn);
    }

    public void clickCheckout() {
        click(checkoutBtn);
    }
}