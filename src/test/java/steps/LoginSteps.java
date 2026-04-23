package steps;

import base.BaseTest;
import io.cucumber.java.en.*;
import org.testng.Assert;
import pages.LoginPage;
import utils.ExcelReader;

import java.io.FileInputStream;
import java.util.Map;
import java.util.Properties;

public class LoginSteps {

    private LoginPage loginPage;
    private Properties config = new Properties();

    public LoginSteps() throws Exception {
        config.load(new FileInputStream("src/test/resources/config.properties"));
    }

    @Given("I am on the login page")
    public void iAmOnTheLoginPage() {
        BaseTest.getDriver().get(config.getProperty("app.url"));
        loginPage = new LoginPage(BaseTest.getDriver());
    }

    @When("I login using data from Excel row {int}")
    public void iLoginUsingDataFromExcelRow(Integer rowIndex) throws Exception {
        String excelPath = "src/test/resources/testdata/Data.xlsx";
        Map<String, String> data =
                ExcelReader.getRowData(excelPath, "Login", rowIndex);

        loginPage.login(data.get("Username"), data.get("Password"));
    }

    @Then("I should see the secure area dashboard")
    public void iShouldSeeTheSecureAreaDashboard() {
        Assert.assertTrue(loginPage.isLoginSuccessful());
    }
}