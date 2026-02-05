package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class InventoryPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Locators
    private By filter = By.className("product_sort_container");
    private By bike = By.id("add-to-cart-sauce-labs-bike-light");
    private By backpack = By.id("add-to-cart-sauce-labs-backpack");
    private By cart = By.className("shopping_cart_link");
    private By cartBadge = By.className("shopping_cart_badge");

    // Filter products
    public void filterByNameDesc() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(filter));
        new Select(driver.findElement(filter)).selectByVisibleText("Name (Z to A)");
    }

    public void filterByPriceLowHigh() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(filter));
        new Select(driver.findElement(filter)).selectByVisibleText("Price (low to high)");
    }

    // Add items to cart with built-in waits
    public void addItemsToCart() {
        WebElement backpackBtn = wait.until(ExpectedConditions.elementToBeClickable(backpack));
        backpackBtn.click();

        WebElement bikeBtn = wait.until(ExpectedConditions.elementToBeClickable(bike));
        bikeBtn.click();
    }

    // Get number of items in cart
    public int getCartCount() {
        try {
            WebElement badge = wait.until(ExpectedConditions.visibilityOfElementLocated(cartBadge));
            return Integer.parseInt(badge.getText());
        } catch (Exception e) {
            return 0; // No items in cart
        }
    }

    // Open cart page
    public void openCart() {
        WebElement cartLink = wait.until(ExpectedConditions.elementToBeClickable(cart));
        cartLink.click();
    }
}
