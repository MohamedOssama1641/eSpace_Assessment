package Base;

import Pages.LoginPage;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;


public class BaseTest {
    protected WebDriver driver;
    protected LoginPage loginPage;

    @BeforeClass
    public void setup(){
        System.setProperty("webdriver.chrome.driver","resources/chromedriver.exe");
        driver = new ChromeDriver();
        navigateToBaseUrl();
        loginPage = new LoginPage(driver);
    }

    @BeforeMethod
    public void navigateToBaseUrl(){
        driver.get("https://opensource-demo.orangehrmlive.com");
    }

    @AfterClass
    public void ending(){
        driver.quit();
    }

    public String getAuthenticatedSessionCookie(){
        Cookie cookie = driver.manage().getCookieNamed("orangehrm");
        return (cookie != null) ? cookie.getValue() : null;
    }
}


