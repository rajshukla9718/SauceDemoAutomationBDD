package steps;

import io.cucumber.java.en.*;
import org.testng.Assert;
import pages.LoginPage;
import pages.ProductsPage;
import utils.DataManager;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Map;

public class LoginSteps {

    private static final Logger log =
            LogManager.getLogger(LoginSteps.class);

    LoginPage loginPage = new LoginPage();
    ProductsPage productsPage = new ProductsPage();

    @Given("I login as a standard user")
    public void loginAsStandardUser() {

        log.info("Starting login with valid standard user credentials");

        Map<String, String> user = DataManager.getUser("validUser");

        log.debug("Username used: {}", user.get("username"));

        loginPage.login(
                user.get("username"),
                user.get("password")
        );

        log.info("Login submitted. Verifying Products page visibility");

        boolean isVisible = productsPage.isProductsPageVisible();

        Assert.assertTrue(
                isVisible,
                "Products page not visible after login."
        );

        log.info("Login successful. Products page loaded.");
    }

    @Given("I attempt login with invalid credentials")
    public void invalidLogin() {

        log.info("Attempting login with invalid credentials");

        Map<String, String> user = DataManager.getUser("invalidUser");

        log.debug("Invalid username used: {}", user.get("username"));

        loginPage.login(
                user.get("username"),
                user.get("password")
        );

        log.info("Invalid login attempt submitted");
    }

    @Then("I should see an authentication error message")
    public void validateError() {

        log.info("Validating authentication error message");

        boolean errorDisplayed =
                loginPage.isErrorMessageDisplayed();

        Assert.assertTrue(
                errorDisplayed,
                "Error message not displayed."
        );

        log.info("Error message displayed successfully");

        boolean loginButtonVisible =
                loginPage.isLoginButtonVisible();

        Assert.assertTrue(
                loginButtonVisible,
                "User navigated away from login page."
        );

        log.info("User remains on login page. Validation complete.");
    }
}