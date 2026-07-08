package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CartPage {
    private WebDriver driver;
    private WebDriverWait wait;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    private By txt_productname = By.xpath("//div[@class='inventory_item_name']");

    public List<String> verifyCartInformation1(){
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(txt_productname));
        List<WebElement> listproductname = driver.findElements(txt_productname);
        List<String> list = new ArrayList<>();
        for( WebElement x: listproductname){
            list.add(x.getText());
        }
        Collections.sort(list);
        return list;
    }

    private By btn_checkout = By.id("checkout");
    public CheckoutPageStepOnePage clickCheckout(){
        wait.until(ExpectedConditions.elementToBeClickable(btn_checkout));
        driver.findElement(btn_checkout).click();
        return new CheckoutPageStepOnePage(driver);
    }

}
