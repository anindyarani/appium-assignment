package page;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebElement;

public class GlobalPage extends BasePage{
    public GlobalPage(AndroidDriver driver) {
        super(driver);}


    @AndroidFindBy(accessibility = "View menu")
    private WebElement navbarViewMenu;

    @AndroidFindBy(accessibility = "Login Menu Item")
    private WebElement loginMenuItem;

    @AndroidFindBy (id = "com.saucelabs.mydemoapp.android:id/cartTV")
    private WebElement cartCount;

    public void clickViewMenu() {
        navbarViewMenu.click();
    }

    public void clickLoginMenuItem() {
        loginMenuItem.click();
    }

    //Untuk Assertion Successfully Add To Cart
    public int getCartCount() {
        try {
            // Cek apakah elemen ada di layar
            if (cartCount.isDisplayed()) {
                return Integer.parseInt(cartCount.getText());
            }
        } catch (Exception e) {
            // Jika elemen tidak ditemukan (masih 0), kembalikan angka 0
            return 0;
        }
        return 0;
    }



}
