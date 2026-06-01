package Pages;

import Utilities.GWD;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

public class DialogContent extends ParentPage{

    public DialogContent() {
        PageFactory.initElements(GWD.getDriver(),this);
    }

    @FindBy(xpath = "//input[@id='customer.firstName']")
    public WebElement firstName;

    @FindBy(xpath = "//input[@id='customer.lastName']")
    public WebElement lastName;

    @FindBy(xpath = "//input[@id='customer.address.street']")
    public WebElement adress;

    @FindBy(xpath = "//input[@id='customer.address.city']")
    public WebElement city;

    @FindBy(xpath = "//input[@id='customer.address.state']")
    public WebElement state;

    @FindBy(xpath = "//input[@id='customer.address.zipCode']")
    public WebElement zioCode;

    @FindBy(xpath = "//input[@id='customer.phoneNumber']")
    public WebElement phone;

    @FindBy(xpath = "//input[@id='customer.ssn']")
    public WebElement ssn;

    @FindBy(xpath = "//input[@id='customer.username']")
    public WebElement username;

    @FindBy(xpath = "//input[@id='customer.password']")
    public WebElement password;

    @FindBy(xpath = "//input[@id='repeatedPassword']")
    public WebElement confirmPassword;

    @FindBy(xpath = "//input[@value='Register']")
    public WebElement confirmRegister;

    @FindBy(xpath = "//div[@id='rightPanel']/h1")
    public WebElement welcome;


    // For Bill Payment Page
    @FindBy(xpath = "//input[@name='payee.name']")
    public WebElement payeeName;

    @FindBy(xpath = "//input[@name='payee.address.street']")
    public WebElement payeeAdress;

    @FindBy(xpath = "//input[@name='payee.address.city']")
    public WebElement payeeCity;

    @FindBy(xpath = "//input[@name='payee.address.state']")
    public WebElement payeeState;

    @FindBy(xpath = "//input[@name='payee.address.zipCode']")
    public WebElement payeeZipCode;

    @FindBy(xpath = "//input[@name='payee.phoneNumber']")
    public WebElement payeePhone;

    @FindBy(xpath = "//input[@name='payee.accountNumber']")
    public WebElement payeeAccount;

    @FindBy(xpath = "//input[@name='verifyAccount']")
    public WebElement payeeVerifyAccount;

    @FindBy(xpath = "//input[@name='amount']")
    public WebElement payeeAmount;

    @FindBy(xpath = "//input[@value='Send Payment']")
    public WebElement btnPayeeSendPayment;

    @FindBy(xpath = "//div[@id='billpayResult']")
    public WebElement payeePaymentSuccess;

    @FindBy(xpath = "//select[@id='type']")
    public WebElement accountTypeDwopDown;

//    @FindBy(xpath = "(//div[@id='openAccountForm']/form/p/b)[2]")
//    public WebElement minimum;

    @FindBy(xpath = "//div[@id='rightPanel']")
    public WebElement messageBoxDC;

    @FindBy(xpath = "//input[@value='Open New Account']")
    public WebElement btnNewAccount;

    @FindBy(xpath = "//div[@id='openAccountResult']/h1")
    public WebElement Opened;

    // Oyrenme merhelesinde oldugumuz ucun bu dersimizdeki elementleri bura elave etdik
    // Real layihelerde eger yuxarida element yaradilirsa case de mutleq yaradilmalidir
    public WebElement getWebElement(String key){
        switch (key.trim()){ // toLowerCase veya ignoreCase elave etmek olardi
            case "accountTypeDwopDown" : return accountTypeDwopDown ;
            case "messageBoxDC" : return messageBoxDC ;
            case "btnNewAccount" : return btnNewAccount ;
            case "Opened" : return Opened ;
            default: return null;
        }
    }

    public void waitUntilTextContains (WebElement element, String expected){
        // Web-de bezen elementler (icersindeki text-ler) gec yuklendiyi ucun
        // MessageBox sistemi ucun  elave vaxt (gozleme) teyin edirik ki
        // Assert etmezden evvel emin olaq ki artiq text oz yerindedi
        wait.until(ExpectedConditions.visibilityOf(element)); // elementi gozledi
        wait.until(ExpectedConditions.textToBePresentInElement(element,expected)); // elementin icindeki texti
    }


    public void verifyMessageContainsText (String expectedText){ //reusable
        // Artiq Dialoq Content bolmesinde cixacaq her sozu burdan dogrulamaq
        // mumkun olacaq
        waitUntilTextContains(messageBoxDC,expectedText);

        wait.until(ExpectedConditions.visibilityOf(messageBoxDC));
        String actualText = messageBoxDC.getText().toLowerCase();

        Assert.assertTrue(actualText.contains(expectedText.toLowerCase()),
                "Expected text not found : " + expectedText);

    }
}
