package scripts;

import org.testng.Assert;
import org.testng.annotations.Test;
import genericLib.BaseClass;
import pom.HomePage;

public class TestCase_05_NavigateViaHover extends BaseClass {
    @Test
    public void navigateToFormalShirts() {
        HomePage hp = new HomePage(driver);
        hp.hoverMen(driver, utilities);
        hp.openFormalShirts();

        // Assertion: Verify the title of the Formal Shirts page
        String expectedTitle = "Men Formal Dress | Buy Best Formal Shirt For Men Online - Monte Carlo";
        Assert.assertTrue(driver.getTitle().contains(expectedTitle), "Not on the Formal Shirts page.");
    }
}