package page;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebElement;


public class DetailProductPage extends BasePage{
    public DetailProductPage(AndroidDriver driver) {
        super(driver);}

    @AndroidFindBy(uiAutomator = "new UiSelector().resourceId(\"com.saucelabs.mydemoapp.android:id/productIV\").instance(0)")
    private WebElement productTitle;

    //Assert = in detail product page
    public boolean isProductTitlePresent() {
        return productTitle.isDisplayed();
    }


    @AndroidFindBy(uiAutomator = "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().description(\"Tap to add product to cart\"))")
    private WebElement addToCartButton;

    @AndroidFindBy(accessibility = "Displays number of items in your cart")
    private WebElement cartNavbarIcon;



    public void addToCart()
    {
        addToCartButton.click();
    }

    public boolean isAddToCartVisible() {
        return addToCartButton.isDisplayed();
    }

    public void openCart(){
        cartNavbarIcon.click();
    }
}
