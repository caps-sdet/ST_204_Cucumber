package StepDefinitions;

import Pages.DialogContent;
import Pages.LeftNav;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class _01_Register {
    LeftNav ln = new LeftNav();
    DialogContent dc = new DialogContent();


    @And("Click register button on the LeftNav")
    public void clickRegisterButtonOnTheLeftNav() {
        ln.myClick(ln.btnRegister);
    }

    @And("Fill in the required fields ont the DialogContent")
    public void fillInTheRequiredFieldsOntTheDialogContent() {

        dc.mySendKeys(dc.firstName,"5646666666666");
        dc.mySendKeys(dc.lastName,"64567456435");
        dc.mySendKeys(dc.adress,"654363564");
        dc.mySendKeys(dc.city,"64536345");
        dc.mySendKeys(dc.state,"56345654");
        dc.mySendKeys(dc.zioCode,"3454");
        dc.mySendKeys(dc.phone,"454354356");
        dc.mySendKeys(dc.ssn,"433");

        // Esas hisse
        dc.mySendKeys(dc.username,"user2605");
        dc.mySendKeys(dc.password,"user2605");
        dc.mySendKeys(dc.confirmPassword,"user2605");

    }

    @When("Click register button on the DialogContent")
    public void clickRegisterButtonOnTheDialogContent() {
        dc.myClick(dc.confirmRegister);
    }

    @Then("User sould registered successfully")
    public void userSouldRegisteredSuccessfully() {
        System.out.println("Qeydiyyat ugurludur");
        Assert.assertTrue(dc.welcome.getText().toLowerCase().contains("welcome"));
    }

    @And("Click logout button on the LeftNav")
    public void clickLogoutButtonOnTheLeftNav() {
        ln.myClick(ln.btnLogout);
    }
}
