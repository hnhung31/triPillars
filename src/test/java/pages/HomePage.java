package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

public class HomePage {
    private WebDriver driver;
    private WebDriverWait wait;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    private By txt_productname = By.xpath("//div[@data-test='inventory-item-name']");
    private By dropdownSort = By.cssSelector("select[data-test='product-sort-container']");
    private By priceProduct = By.cssSelector("div[data-test='inventory-item-price']");
    private By btn_addToCart1 = By.id("add-to-cart-sauce-labs-onesie");
    private By btn_addToCart2 = By.id("add-to-cart-sauce-labs-bike-light");
    private By iconCart = By.cssSelector("a[data-test='shopping-cart-link']");
    private By numberProductIntoCart = By.xpath("//span[@data-test='shopping-cart-badge']");

    private By productName1 = By.xpath("//button[@name='remove-sauce-labs-onesie']/ancestor::div[@data-test='inventory-item-description']//div[@data-test='inventory-item-name']");
    private By productName2 = By.xpath("//button[@name='remove-sauce-labs-bike-light']/ancestor::div[@data-test='inventory-item-description']//div[@data-test='inventory-item-name']");

    public List<String> verifyCartInformation(){
        String product1= driver.findElement(productName1).getText();
        String product2 = driver.findElement(productName2).getText();
        List<String> list = new ArrayList<>();
        list.add(product1);
        list.add(product2);
        Collections.sort(list);
        return list;
    }

    public Boolean verifyDuplicateProductName(){
        wait.until(ExpectedConditions.visibilityOfAllElements(driver.findElements(txt_productname)));
        HashSet<String> set = new HashSet<>();
        List<WebElement> list = driver.findElements(txt_productname);
        for( WebElement x: list){
            if(set.size()!=0){
                set.add(x.getText());
            } else if(set.contains(x.getText())){
                return false;
            } else {
                set.add(x.getText());
            }
        }
        return true;
    }

    public void clickDropdown(){
        Select select = new Select(driver.findElement(dropdownSort));
        select.selectByValue("lohi");
    }

    public Boolean getListPriceProduct(){
        List<WebElement> list = driver.findElements(priceProduct);
        List<Double> result = new ArrayList<>();
        for(WebElement x: list){
            Double m = Double.parseDouble(x.getText().substring(1));
            result.add(m);
        }
        for(int i=0;i<result.size()-1;i++){
            if(result.get(i)>result.get(i+1)){
                return false;
            }
        }
        return true;
    }

    public void clickAddToCart(){
        wait.until(ExpectedConditions.elementToBeClickable(btn_addToCart1));
        driver.findElement(btn_addToCart1).click();
        driver.findElement(btn_addToCart2).click();
    }

    public int numberProductIntoCart(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(numberProductIntoCart));
        String number = driver.findElement(numberProductIntoCart).getText();
        return Integer.parseInt(number);
    }

    public CartPage clickCartIcon(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(numberProductIntoCart));
        driver.findElement(iconCart).click();
        return new CartPage(driver);
    }
}
