package StepDefinitions;

import Pages.DialogContent;
import Pages.LeftNav;
import Utilities.AuthHelper;
import com.github.javafaker.Faker;
import io.cucumber.java.en.And;

public class _01_AuthSteps {
    @And("User register and logs in via helper")
    public void userRegisterAndLogsInViaHelper() {
        // Stepler hissesinde qarsiq kodlar olmamalidir, sadece 1 setirle hell edirik
        AuthHelper.registerLogin();
    }
}
