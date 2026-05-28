package Pages;

import Utilities.GWD;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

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


}
