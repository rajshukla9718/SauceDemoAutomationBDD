package pages;

import org.openqa.selenium.By;

public class CheckoutCompletePage extends BasePage {

    private By confirmationHeader = By.className("complete-header");
    private By confirmationMessage = By.className("complete-text");

    public CheckoutCompletePage() {
        super();
    }

    public boolean isOrderConfirmationVisible() {
        return isVisible(confirmationHeader);
    }

    public String getConfirmationMessage() {
        return getText(confirmationMessage);
    }

    public void verifyOrderCompleted() {
        if (!isOrderConfirmationVisible()) {
            throw new AssertionError("Order confirmation page not displayed.");
        }
    }
}