package StepDefinitions;

import Pages.DialogContent;
import Pages.LeftNav;
import Utilities.GWD;
import Utilities.Tools;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class _03_BillPayment {
    LeftNav ln = new LeftNav();
    DialogContent dc = new DialogContent();

    @When("User navigates to Bill Pay page")
    public void userNavigatesToBillPayPage() {
        ln.myClick(ln.billPay);
        String billPayUrl = GWD.getDriver().getCurrentUrl();
        Assert.assertTrue(billPayUrl.toLowerCase().contains("billpay"));
        System.out.println("Bill Pay page-e gedildi");

        // Todo Bu url uzerinde dogrulamani nece edim (Hansi classa elave) ki,
        //  herzaman url uzerinde dogrulama ederken bu metodu cagirim
        //  ve url-de hansi sozun kecdiyini manual daxil edib Assert edim ?
    }

    @And("User enters bill information for Electricity")
    public void userEntersBillInformationForElectricity() {

        String account = Tools.faker.idNumber().valid();

        dc.mySendKeys(dc.payeeName, "Electricity");
        dc.mySendKeys(dc.payeeAdress, Tools.faker.address().streetAddress());
        dc.mySendKeys(dc.payeeCity,Tools.faker.address().city());
        dc.mySendKeys(dc.payeeState,Tools.faker.address().state());
        dc.mySendKeys(dc.payeeZipCode,Tools.faker.address().zipCode());
        dc.mySendKeys(dc.payeePhone,Tools.faker.phoneNumber().phoneNumber());
        dc.mySendKeys(dc.payeeAccount,account);
        dc.mySendKeys(dc.payeeVerifyAccount,account);
        dc.mySendKeys(dc.payeeAmount,Tools.faker.number().digits(2));

        System.out.println("Melumatlar dolduruldu");
        Tools.wait(2);
    }

    @And("User click to Send Payment button on the Dialog Content")
    public void userClickToSendPaymentButtonOnTheDialogContent() {
        dc.myClick(dc.btnPayeeSendPayment);
        System.out.println("Payment Send edildi");
    }

    @Then("User should be pay successfully")
    public void userShouldBePaySuccessfully() {

//        Assert.assertTrue(dc.payeePaymentSuccess.getText().toLowerCase().contains("success"));
//        System.out.println("Odenis ugurlu oldu");
    }
}
