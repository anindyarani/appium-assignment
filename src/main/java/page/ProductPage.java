package page;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebElement;

public class ProductPage extends BasePage {
    public ProductPage(AndroidDriver driver) {
        super(driver);
    }

    @AndroidFindBy(accessibility = "title")
    private WebElement title;

    @AndroidFindBy (uiAutomator = "new UiSelector().resourceId(\"com.saucelabs.mydemoapp.android:id/productIV\").instance(0)")
    private WebElement product;

    //Assert = in product page
    public boolean isTitlePresent() {
        return title.isDisplayed();
    }

    public void clickProduct(){
        product.click();
    }
}