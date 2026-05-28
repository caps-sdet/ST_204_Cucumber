package Pages;

import Utilities.GWD;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LeftNav extends ParentPage {

    public LeftNav() {
        PageFactory.initElements(GWD.getDriver(),this);
    }

    @FindBy(xpath = "//input[@name='username']")
    public WebElement username;

    @FindBy(xpath = "//input[@name='password']")
    public WebElement password;

    @FindBy(xpath = "//input[@value='Log In']")
    public WebElement btnLogin;

    @FindBy(xpath = "//a[text()='Register']")
    public WebElement btnRegister;

    @FindBy(xpath = "//a[text()='Log Out']")
    public WebElement btnLogout;

    @FindBy(xpath = "//a[text()='Bill Pay']")
    public WebElement billPay;

}
