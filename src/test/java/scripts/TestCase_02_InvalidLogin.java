package scripts;

import org.testng.Assert;
import org.testng.annotations.Test;
import genericLib.BaseClass;
import pom.LoginPage;

public class TestCase_02_InvalidLogin extends BaseClass {
    @Test
    public void invalidLoginTest() throws Exception {
        LoginPage lp = new LoginPage(driver);
        lp.clickLogin();
        lp.performLogin(readProperty.getData("invalidEmail"), readProperty.getData("invalidPassword"));
        
        // Assertion: Verify that the error message is displayed
        Assert.assertTrue(lp.getErrorMessage().isDisplayed(), "Error message for invalid login is not visible.");
    }
}