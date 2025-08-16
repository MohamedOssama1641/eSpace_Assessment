package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AdminManagmentPage extends Pages.BasePage {

    private By usernameInput = By.xpath("//label[text()='Username']/following::input[contains(@class,'oxd-input')]");
    private By searchButtom = By.cssSelector("button[type='submit']");
    private By NumberofResult = By.cssSelector(".orangehrm-horizontal-padding.orangehrm-vertical-padding .oxd-text");
    private By Username = By.cssSelector(".oxd-table-row.oxd-table-row--with-border .oxd-table-cell.oxd-padding-cell:nth-child(2)");
    private By UserRole = By.cssSelector(".oxd-table-row.oxd-table-row--with-border .oxd-table-cell.oxd-padding-cell:nth-child(3)");
    private By Status = By.cssSelector(".oxd-table-row.oxd-table-row--with-border .oxd-table-cell.oxd-padding-cell:nth-child(5)");
    private By DeleteButton = By.cssSelector(".oxd-icon.bi-trash\n");
    private By DeleteErrorMessage = By.id("oxd-toaster_1");


    public AdminManagmentPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
    }

    public void searchUsername(String Text){
        enterText(usernameInput,Text);
    }

    public void clickSearch(){
        clickElement(searchButtom);
    }

    public String GetNumberOfResults(){
        return getElementText(NumberofResult);
    }

    public String GetUsername(){
        return getElementText(Username);
    }

    public String GetUserRole(){
        return getElementText(UserRole);
    }

    public String GetUserStatus(){
        return getElementText(Status);
    }

    public void clickDelete(){
        clickElement(DeleteButton);
    }

    public String GetDeleteError(){
        return getElementText(DeleteErrorMessage);
    }
}
