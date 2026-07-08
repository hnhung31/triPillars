package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutCompleted {
    private WebDriver driver;
    private WebDriverWait wait;

    public CheckoutCompleted(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    private By lbl_completed = By.xpath("//h2[@data-test='complete-header']");
    public String getMessage(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(lbl_completed));
        return driver.findElement(lbl_completed).getText();
    }

}
