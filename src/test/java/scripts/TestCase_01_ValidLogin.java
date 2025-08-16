package scripts;

import org.testng.Assert;
import org.testng.annotations.Test;
import genericLib.BaseClass;
import pom.LoginPage;

public class TestCase_01_ValidLogin extends BaseClass {
    @Test
    public void validLoginTest() throws Exception {
        LoginPage lp = new LoginPage(driver);
        lp.clickLogin();
        lp.performLogin(readProperty.getData("email"), readProperty.getData("password"));
        
        // Assertion: Verify URL changes to the account page after successful login
        String expectedUrl = "https://www.montecarlo.in/account";
        Assert.assertEquals(driver.getCurrentUrl(), expectedUrl, "Login was not successful.");
    }
}