package tests;

import bases.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

import java.util.List;

public class TestMiniFlow  extends BaseTest {
     @Test(description = "Verify purchase flow with price validation")
    public void verifyPurchaseFlowWithPriceValidation(){
         LoginPage loginPage = new LoginPage(driver);
         //Step1
         HomePage homePage= loginPage.performLogin("standard_user","secret_sauce");
         String currentUrl = driver.getCurrentUrl();
         Assert.assertEquals(currentUrl,"https://www.saucedemo.com/inventory.html","Khong the dang nhap duoc");

         //Step2
         Boolean result = homePage.verifyDuplicateProductName();
         Assert.assertTrue(result,"Co san pham bi duplicate");

         //Step3
         homePage.clickDropdown();
         Boolean result_sort = homePage.getListPriceProduct();
         Assert.assertTrue(result_sort,"Khong sort dung");

         //Step4
         homePage.clickAddToCart();
         Assert.assertEquals(homePage.numberProductIntoCart(),2,"Khong dung so luong");

         //Step5
         List<String> list1 = homePage.verifyCartInformation();
         CartPage cartPage = homePage.clickCartIcon();
          List<String> list2 = cartPage.verifyCartInformation1();
          Assert.assertTrue(list1.equals(list2),"Khong khop san pham");
          CheckoutPageStepOnePage checkoutPageStepOnePage=  cartPage.clickCheckout();
         //Step6
         CheckoutPageStepTwoPage checkoutPageStepTwoPage = checkoutPageStepOnePage.enterInformation("Test","User","70000");
         //Step7
         Boolean priceCalculation = checkoutPageStepTwoPage.verifyPriceCalculation();
         Assert.assertTrue(priceCalculation,"Tinh toan sai");

         //Step8
         CheckoutCompleted checkoutCompleted = checkoutPageStepTwoPage.clickFinish();
         Assert.assertEquals(checkoutCompleted.getMessage(),"Thank you for your order!","Dat hang khong duoc");


     }
}
