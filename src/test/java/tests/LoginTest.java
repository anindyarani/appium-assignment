package tests;

import org.openqa.selenium.support.ui.WebDriverWait;
import page.DetailProductPage;
import page.ProductPage;
import core.DriverManager;
import page.GlobalPage;
import page.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

import static core.DriverManager.driver;

public class LoginTest extends tests.BaseTest {
    @Test
    public void e2eFlow() {
        // Use for: go to login page entrypoint
        GlobalPage globalPage = new GlobalPage(DriverManager.getDriver());

        // Use for: input username, password and click login button
        LoginPage loginPage = new LoginPage(DriverManager.getDriver());

        // Use for: assert login success
        ProductPage productPage = new ProductPage(DriverManager.getDriver());

        //Use For Add To Cart
        DetailProductPage detailProductPage = new DetailProductPage((DriverManager.getDriver()));

        //Direct To Login Page
        globalPage.clickViewMenu();
        globalPage.clickLoginMenuItem();

        //Proses Login
        loginPage.login("bod@example.com", "10203040");

        //Assertion Login
        Assert.assertTrue(productPage.isTitlePresent());

        //Klik product
        productPage.clickProduct();

        //Assertion Detail Product is Display
        Assert.assertTrue(detailProductPage.isProductTitlePresent());


        // Proses Add To Cart
        int beforeCount = globalPage.getCartCount();//ambil jumlah cart sebelum add to cart
        detailProductPage.addToCart();

        //Tunggu sampai jumlah cart +1
        WebDriverWait wait = new WebDriverWait(driver.get(), Duration.ofSeconds(10));
        wait.until(d -> globalPage.getCartCount() == beforeCount + 1);

        //Assertion Successfully Add Product To Cart
        int afterCount = globalPage.getCartCount();
        Assert.assertEquals(afterCount, beforeCount + 1, "Badge keranjang tidak bertambah!");
    }
}
