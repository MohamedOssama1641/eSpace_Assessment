package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MainPage extends Pages.BasePage {
    private By adminButton = By.xpath("//span[text()='Admin']");

    public MainPage(WebDriver driver) {
        super(driver);
        this.driver =driver;
    }

    public AdminManagmentPage clickAdmin(){
        clickElement(adminButton);
        return new AdminManagmentPage(driver);
    }

}
