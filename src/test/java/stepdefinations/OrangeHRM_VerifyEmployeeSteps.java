package stepdefinations;

import OrangeHRM.BaseTest;
import pages.*;
import pages.OrangeHRM_Pages.AddEmployeePage;
import pages.OrangeHRM_Pages.LoginPage;
import pages.OrangeHRM_Pages.PIMPage;
import io.cucumber.java.en.*;
import org.testng.Assert;

public class OrangeHRM_VerifyEmployeeSteps extends BaseTest {

    LoginPage loginPage;
    PIMPage pimPage;
    AddEmployeePage addPage;

    String empId;

    @Given("user is logged into OrangeHRM")
    public void loginToOrangeHRM() {
        loginPage = new LoginPage(driver, wait);
        loginPage.login("Admin", "admin123");
    }

    @When("user navigates to PIM module")
    public void userNavigatesToPIM() {
        pimPage = new PIMPage(driver, wait);
        pimPage.goToPIM();
    }

    @When("user clicks Add Employee and enters employee details")
    public void userAddsEmployee() throws Exception {
        pimPage.clickAdd();
        addPage = new AddEmployeePage(driver, wait);
        empId = addPage.addEmployeeDetails();
    }

    @When("user searches employee using generated ID")
    public void searchEmployee() {
        pimPage.goToPIM();
        pimPage.searchEmployee(empId);
    }

    @Then("the employee should appear in the search results")
    public void verifyEmployee() {
        Assert.assertTrue(
                pimPage.verifyEmployeeInTable(empId),
                "Employee with ID " + empId + " was not found."
        );
    }
}
