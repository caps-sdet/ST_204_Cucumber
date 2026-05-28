package StepDefinitions;

import Pages.DialogContent;
import Pages.LeftNav;
import com.github.javafaker.Faker;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.apache.commons.lang3.RandomStringUtils;
import org.testng.Assert;

public class _01_Register {
    LeftNav ln = new LeftNav();
    DialogContent dc = new DialogContent();

    // Static bir deyishen lazimdir
    // meqsed? register olan zaman random datani yadda saxlasin
    // istifade ? : Login-de bu melumatlar esasionda username ve pass daxil edek
    // registerde yaranir  -> loginde istifade edilir
    // Adeten login ucun her zaman kecerli bir data olur, saytdaki problemi nezere alaraq
    // muveqqeti olaraq yardiriq

    public static String randomData = RandomStringUtils.randomAlphanumeric(8);
    public static String username ;
    public static String password ;
    Faker faker = new Faker();

    @And("Click register button on the LeftNav")
    public void clickRegisterButtonOnTheLeftNav() {
        ln.myClick(ln.btnRegister);
    }

    @And("Fill in the required fields ont the DialogContent")
    public void fillInTheRequiredFieldsOntTheDialogContent() {
        String first_Name = faker.name().firstName();
        String last_Name = faker.name().lastName();
        String adress = faker.address().streetAddress();
        String city = faker.address().city();
        String state = faker.address().state();
        String zipCode = faker.address().zipCode();
        String phone = faker.phoneNumber().phoneNumber();
        String ssn = faker.number().digits(9);
        //Loginde lazimli hisse
        username = faker.name().username();
        password = faker.internet().password();
        // confirmPassword string olaraq yaradilmir, cunki passwor ile eyni olmalidir
        // senbdkeys etdiyimiz zaman bu locatora password-u gondereceyik


        dc.mySendKeys(dc.firstName,first_Name);
        dc.mySendKeys(dc.lastName,last_Name);
        dc.mySendKeys(dc.adress,adress);
        dc.mySendKeys(dc.city,city);
        dc.mySendKeys(dc.state,state);
        dc.mySendKeys(dc.zioCode,zipCode);
        dc.mySendKeys(dc.phone,phone);
        dc.mySendKeys(dc.ssn,ssn);

        // Esas hisse
        dc.mySendKeys(dc.username,username);
        dc.mySendKeys(dc.password,password);
        dc.mySendKeys(dc.confirmPassword,password);

        System.out.println("username = " + username);
        System.out.println("password = " + password);

        // Eyni data ile girish randomu
//        dc.mySendKeys(dc.firstName,randomData);
//        dc.mySendKeys(dc.lastName,randomData);
//        dc.mySendKeys(dc.adress,randomData);
//        dc.mySendKeys(dc.city,randomData);
//        dc.mySendKeys(dc.state,randomData);
//        dc.mySendKeys(dc.zioCode,randomData);
//        dc.mySendKeys(dc.phone,randomData);
//        dc.mySendKeys(dc.ssn,randomData);
//
//        // Esas hisse
//        dc.mySendKeys(dc.username,randomData);
//        dc.mySendKeys(dc.password,randomData);
//        dc.mySendKeys(dc.confirmPassword,randomData);
//
//        System.out.println("randomData = " + randomData);

        //kohne usul
//        dc.mySendKeys(dc.firstName,"5646666666666");
//        dc.mySendKeys(dc.lastName,"64567456435");
//        dc.mySendKeys(dc.adress,"654363564");
//        dc.mySendKeys(dc.city,"64536345");
//        dc.mySendKeys(dc.state,"56345654");
//        dc.mySendKeys(dc.zioCode,"3454");
//        dc.mySendKeys(dc.phone,"454354356");
//        dc.mySendKeys(dc.ssn,"433");
//
//        // Esas hisse
//        dc.mySendKeys(dc.username,"user2605");
//        dc.mySendKeys(dc.password,"user2605");
//        dc.mySendKeys(dc.confirmPassword,"user2605");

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
