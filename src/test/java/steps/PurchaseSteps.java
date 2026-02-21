package steps;

import io.cucumber.java.en.*;
import org.testng.Assert;
import pages.ProductsPage;
import pages.CartPage;
import pages.CheckoutPage;
import pages.CheckoutCompletePage;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class PurchaseSteps {

    private static final Logger log =
            LogManager.getLogger(PurchaseSteps.class);

    ProductsPage productsPage = new ProductsPage();
    CartPage cartPage = new CartPage();
    CheckoutPage checkoutPage = new CheckoutPage();
    CheckoutCompletePage checkoutCompletePage = new CheckoutCompletePage();

    @When("I add {string} to the cart")
    public void addProductToCart(String productName) {

        log.info("Adding product to cart: {}", productName);

        productsPage.addProductToCart(productName);

        String badgeCount = productsPage.getCartBadgeCount();

        log.info("Cart badge count after adding product: {}", badgeCount);

        // Validate cart badge updates to 1
        Assert.assertEquals(
                badgeCount,
                "1",
                "Cart badge count is incorrect."
        );

        log.info("Product successfully added to cart.");
    }

    @And("I checkout with valid customer details")
    public void checkoutWithValidDetails() {

        log.info("Navigating to Cart page");

        cartPage.goToCart();

        log.info("Clicking checkout button");

        cartPage.clickCheckout();

        log.info("Entering customer details: FirstName=Raj, LastName=Shukla, Zip=400001");

        checkoutPage.enterCustomerDetails("Raj", "Shukla", "400001");

        log.info("Finishing the order");

        checkoutPage.finishOrder();

        log.info("Checkout process completed.");
    }

    @Then("I should see the order confirmation page")
    public void verifyOrderConfirmation() {

        log.info("Validating order confirmation page");

        boolean confirmationVisible =
                checkoutCompletePage.isOrderConfirmationVisible();

        Assert.assertTrue(
                confirmationVisible,
                "Order confirmation page not displayed."
        );

        log.info("Order confirmation page displayed successfully.");
    }
}