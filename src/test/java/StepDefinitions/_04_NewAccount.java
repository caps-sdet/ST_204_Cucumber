package StepDefinitions;

import Pages.DialogContent;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.List;

public class _04_NewAccount {

    DialogContent dc = new DialogContent();

    @Then("Minimum Account Message Should be Displayed")
    public void minimumAccountMessageShouldBeDisplayed(DataTable dt) {
        // Ozunemexsus Assert-ler burada olacaq
        List<String> messages = dt.asList(String.class);

        for (String msg : messages){
            dc.verifyMessageContainsText(msg);
        }
        System.out.println("minumum test olundu");
    }

    @Then("New Account Message Should be Displayed")
    public void newAccountMessageShouldBeDisplayed(DataTable dt) {
        // Ozunemexsus Assert-ler burada olacaq

        List<String> messages = dt.asList(String.class);

        for (String msg : messages){
            dc.verifyMessageContainsText(msg);
        }
        System.out.println("opened test olundu");
    }
}
