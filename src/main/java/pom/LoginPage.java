package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	@FindBy(xpath = "//li[@class='login']")
	private WebElement navigateToLoginPage;

    @FindBy(id = "customer[email]")
    private WebElement emailTextField;

    @FindBy(id = "customer[password]")
    private WebElement passwordTextField;

    @FindBy(xpath = "//span[text()='Login']")
    private WebElement loginButton;
    
    @FindBy(id = "login-form-error")
    private WebElement errorMessage;

    public LoginPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }
    
    public void clickLogin() {
    	navigateToLoginPage.click();
    }
    
    public void performLogin(String email, String password) {
        emailTextField.sendKeys(email);
        passwordTextField.sendKeys(password);
        loginButton.click();
    }
    
    public WebElement getErrorMessage() {
        return errorMessage;
    }
}