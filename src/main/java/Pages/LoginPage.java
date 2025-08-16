package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends Pages.BasePage {
    private final By usernameInput = By.xpath("//input[@name='username']");
    private final By passwordInput = By.xpath("//input[@name='password']");
    private final By LoginButton = By.cssSelector("button.oxd-button.oxd-button--medium.oxd-button--main.orangehrm-login-button");

    public LoginPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
    }

    public void enterUsername(String username){
        enterText(usernameInput,username);
    }

    public void enterPassword(String password){
        enterText(passwordInput,password);
    }

    public MainPage clickLogin(){
        clickElement(LoginButton);
        return new MainPage(driver);
    }

}
