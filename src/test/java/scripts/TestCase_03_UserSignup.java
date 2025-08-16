package scripts;

import org.testng.Assert;
import org.testng.annotations.Test;
import genericLib.BaseClass;
import pom.SignupPage;

public class TestCase_03_UserSignup extends BaseClass {
    @Test
    public void signupTest() throws Exception {
        SignupPage sp = new SignupPage(driver);
        sp.navigateToSignUpForm();
        sp.createNewAccount(
            readProperty.getData("firstName"),
            readProperty.getData("lastName"),
            readProperty.getData("dob"),
            readProperty.getData("email"),
            readProperty.getData("mobile"),
            readProperty.getData("gender"),
            readProperty.getData("password"),
            utilities
        );

        // Assertion: Verify successful registration by checking the URL
        String expectedUrl = "https://www.montecarlo.in";
        Assert.assertTrue(driver.getCurrentUrl().contains(expectedUrl), "User registration was not successful.");
    }
}