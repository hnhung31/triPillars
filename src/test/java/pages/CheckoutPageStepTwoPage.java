package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutPageStepTwoPage {
    private WebDriver driver;
    private WebDriverWait wait;

    public CheckoutPageStepTwoPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    private By btn_finish = By.id("finish");
    private By lbl_itemtotal = By.cssSelector("div[data-test='subtotal-label']");
    private By lbl_tax = By.cssSelector("div[data-test='tax-label']");
    private By lbl_total = By.cssSelector("div[data-test='total-label']");

    public boolean verifyPriceCalculation(){
        Double itemtotal = Double.parseDouble(driver.findElement(lbl_itemtotal).getText().substring(13));
        Double tax = Double.parseDouble(driver.findElement(lbl_tax).getText().substring(6));
        Double total = Double.parseDouble(driver.findElement(lbl_total).getText().substring(8));
        if(Math.abs(total - (itemtotal + tax)) < 0.01){
            return true;
        }
        return false;
    }

    public CheckoutCompleted clickFinish(){
        wait.until(ExpectedConditions.elementToBeClickable(btn_finish));
        driver.findElement(btn_finish).click();
        return new CheckoutCompleted(driver);
    }
}
