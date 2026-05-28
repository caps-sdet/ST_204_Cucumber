package StepDefinitions;

//import io.cucumber.java.en.Given;
//import io.cucumber.java.en.Then;
//import io.cucumber.java.en.When;
import Pages.LeftNav;
import Utilities.GWD;
import Utilities.Tools;
import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

public class _02_Login {
    LeftNav ln = new LeftNav();

    @Given("Navigate to Parabank")
    public void navigate_to_parabank() {
        System.out.println("Parabank saytina gedildi");

        GWD.getDriver().get("https://parabank.parasoft.com/parabank/index.htm");
    }
    @When("Enter username password and click button")
    public void enter_username_password_and_click_button() {
        ln.mySendKeys(ln.username,_01_Register.username);
        // ln.username.sendKeys("emily.carter"); //kohne versiya
        ln.mySendKeys(ln.password, _01_Register.password);
        // ln.password.sendKeys("emily1234");//kohne versiya
        ln.myClick(ln.btnLogin);
        //ln.btnLogin.click();//kohne versiya
        System.out.println("Username ve Password gonderildi");

    }
    // Evvelki versiyamiz
    // WebElement username = GWD.getDriver().findElement(By.xpath("//input[@name='username']"));
    //        username.sendKeys("emily.carter");
    //
    //        WebElement password = GWD.getDriver().findElement(By.xpath("//input[@name='password']"));
    //        password.sendKeys("emily1234");
    //
    //        WebElement btnLogin = GWD.getDriver().findElement(By.xpath("//input[@value='Log In']"));
    //        btnLogin.click();

    @Then("User should login successfully")
    public void user_should_login_successfully() {
        Tools.wait(2);
        String loginUrl = GWD.getDriver().getCurrentUrl();
        Assert.assertTrue(loginUrl.toLowerCase().contains("overview"));
        System.out.println("Girish dogrulandi");
    }
}
