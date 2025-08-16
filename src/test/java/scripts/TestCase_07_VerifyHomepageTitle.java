package scripts;

import org.testng.Assert;
import org.testng.annotations.Test;
import genericLib.BaseClass;

public class TestCase_07_VerifyHomepageTitle extends BaseClass {
    @Test
    public void titleVerificationTest() {
        String expectedTitle = "Online Shopping Brand For Men, Women & Kids - Monte Carlo";
        String actualTitle = driver.getTitle();
        
        // Assertion: Check if the homepage title is correct
        Assert.assertEquals(actualTitle, expectedTitle, "Homepage title does not match.");
    }
}