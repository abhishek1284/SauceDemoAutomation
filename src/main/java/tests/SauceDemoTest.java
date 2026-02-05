package tests;

import base.BaseDriver;
import pages.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class SauceDemoTest {

    public static void main(String[] args) {

        // 1️⃣ Start Browser
        BaseDriver.startBrowser();
        WebDriver driver = BaseDriver.driver;
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            // 2️⃣ Login Page
            LoginPage login = new LoginPage(driver);

            // ❌ Invalid login
            login.login("locked_out_user", "secret_sauce");
            String error = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector("h3[data-test='error']"))).getText();
            System.out.println("Error (invalid login): " + error);

            Thread.sleep(3000); // 👀 Pause to see error message

            driver.navigate().refresh();
            Thread.sleep(2000);

            // ✅ Valid login
            login.login("standard_user", "secret_sauce");
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("shopping_cart_link")));
            System.out.println("✅ Logged in successfully");

            Thread.sleep(3000); // 👀 Pause to see inventory page

            // 3️⃣ Inventory Page
            InventoryPage inventory = new InventoryPage(driver);

            // Filter products
            inventory.filterByNameDesc();
            Thread.sleep(2000); // 👀 Pause to see filter effect
            inventory.filterByPriceLowHigh();
            Thread.sleep(2000);

            // Add items to cart
            inventory.addItemsToCart();
            System.out.println("Items added to cart: " + inventory.getCartCount());
            Thread.sleep(3000); // 👀 Pause to see items in cart

            // 4️⃣ Open cart and click checkout
            inventory.openCart();
            System.out.println("Cart opened");
            Thread.sleep(3000);

            CartPage cart = new CartPage(driver);
            cart.checkout();
            System.out.println("Checkout button clicked");
            Thread.sleep(3000); // 👀 Pause to see checkout page

            // 5️⃣ Complete checkout
            CheckoutPage checkout = new CheckoutPage(driver);
            checkout.completeCheckout("Abhishek", "Pradhan", "44600");
            System.out.println("Checkout details filled");
            Thread.sleep(3000); // 👀 Pause to see finish page

            // 6️⃣ Verify order success
            String msg = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.className("complete-header"))).getText();
            System.out.println("✅ Order Status: " + msg);

            Thread.sleep(5000); // 👀 Extra pause to see confirmation

        } catch(Exception e){
            e.printStackTrace();
        } finally {
            // 7️⃣ Close Browser
            BaseDriver.closeBrowser();
        }
    }
}

