package AllScenarios;

import Base.BaseTest;
import Pages.AdminManagmentPage;
import Pages.MainPage;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;


import io.restassured.response.Response;
import static io.restassured.RestAssured.*;

public class MainTest extends BaseTest {

    @Test(priority = 1)
    public void testLoginAndAdminSearch(){
        SoftAssert softAssert = new SoftAssert();

        // Login
        loginPage.enterUsername("Admin");
        loginPage.enterPassword("admin123");
        MainPage mainPage = loginPage.clickLogin();

        // Navigate to Admin page
        AdminManagmentPage adminManagmentPage = mainPage.clickAdmin();

        // Search for Admin user
        adminManagmentPage.searchUsername("Admin");
        adminManagmentPage.clickSearch();

        // Verify search results
        softAssert.assertTrue(adminManagmentPage.GetNumberOfResults().contains("1"),"Error in number of Records");
        softAssert.assertEquals(adminManagmentPage.GetUsername(),"Admin","Error in Username");
        softAssert.assertEquals(adminManagmentPage.GetUserRole(),"Admin","Error in UserRole");
        softAssert.assertEquals(adminManagmentPage.GetUserStatus(),"Enabled","Error in Status");

        // Verify delete action
        adminManagmentPage.clickDelete();
        softAssert.assertTrue(adminManagmentPage.GetDeleteError().contains("Cannot be deleted"),"Error in Delete");

        // Execute all assertions
        softAssert.assertAll();
    }

    @Test(priority = 2)
    public void addCandidateWithSessionToken() {
        //Get session cookie with validation
        String sessionCookie = getAuthenticatedSessionCookie();

        // Candidate data
        String jsonBody = """
        {
        "firstName": "Mohamed",
        "middleName": "Ossama",
        "lastName": "Zakariya",
        "email": "Ossamamohamed582@gmail.com",
        "contactNumber": "123456789",
        "keywords": "Automation, QA, Selenium"
        }
        """;

        // Send API request
        Response response = given()
                .baseUri("https://opensource-demo.orangehrmlive.com/web/index.php/api/v2/recruitment/candidates")
                .cookie("orangehrm", sessionCookie)
                .contentType("application/json")
                .body(jsonBody)
                .when()
                .post()
                .then()
                .statusCode(200)
                .extract().response();

        System.out.println("API Response: " + response.asPrettyString());
    }
}
