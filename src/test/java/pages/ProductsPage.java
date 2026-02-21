package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductsPage extends BasePage {

    private By productsTitle = By.className("title");
    private By cartBadge = By.className("shopping_cart_badge");

    public ProductsPage() {
        super();
    }

    public boolean isProductsPageVisible() {
        return isVisible(productsTitle);
    }

    public void addProductToCart(String productName) {
        By addButton = By.xpath(
                "//div[text()='" + productName + "']" +
                        "/ancestor::div[@class='inventory_item']" +
                        "//button"
        );

        click(addButton);
    }

    public String getCartBadgeCount() {
        return getText(cartBadge);
    }
}