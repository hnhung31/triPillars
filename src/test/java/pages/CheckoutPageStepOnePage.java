package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutPageStepOnePage {
    private WebDriver driver;
    private WebDriverWait wait;

    public CheckoutPageStepOnePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    private By txt_firstname = By.id("first-name");
    private By txt_lastname = By.id("last-name");
    private By txt_zipCode = By.id("postal-code");
    private By btn_continue = By.id("continue");

    public CheckoutPageStepTwoPage enterInformation(String firstname, String lastname, String zipcode){
        wait.until(ExpectedConditions.visibilityOfElementLocated(txt_firstname));
        Actions actions = new Actions(driver);
        actions.moveToElement(driver.findElement(txt_firstname)).click().sendKeys(firstname).perform();
        actions.moveToElement(driver.findElement(txt_lastname)).click().sendKeys(lastname).perform();
        actions.moveToElement(driver.findElement(txt_zipCode)).click().sendKeys(zipcode).perform();
        driver.findElement(btn_continue).click();
        return new CheckoutPageStepTwoPage(driver);
    }


}
