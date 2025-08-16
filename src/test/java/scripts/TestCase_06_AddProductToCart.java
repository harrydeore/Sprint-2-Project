package scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import genericLib.BaseClass;
import pom.AddToCart;

public class TestCase_06_AddProductToCart extends BaseClass {
    @Test
    public void addSingleItemToCartTest() throws InterruptedException {
        AddToCart ac = new AddToCart(driver);
        
        // 1. Go to the MEN category page
        ac.clickMenCategory();
        Thread.sleep(2000); // Allow products to load
        
        // 2. Use your method to select product, quick view, add to cart, and close
        ac.selectProduct1(driver);
        Thread.sleep(1000); // Allow cart count to update
        
        ac.goToCart();
        
        WebElement qtyInput = driver.findElement(By.xpath("//input[@class='quantity-selector__input text--xsmall' and @name='updates[]']"));
        String quantity = qtyInput.getAttribute("value");
        Assert.assertEquals(quantity, "1", "Cart quantity is not 1 as expected.");

    }
}