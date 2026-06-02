package Utilities;

import Pages.DialogContent;
import Pages.LeftNav;
import com.github.javafaker.Faker;

public class AuthHelper {

    public static String lastUsername ;
    public static String lastPassword;
    // son yaradilan istifadeci melumatlari
    // eger loginle bagli problem yashanarsa artiq bu bolmeden
    // data-lari alib debug ve ya manual yoxlama ede bileceyik

    public static void registerLogin (){
        lastUsername = Tools.faker.name().username()+Tools.faker.number().digits(7);
        lastPassword = Tools.faker.internet().password()+Tools.faker.number().digits(3);

        LeftNav ln = new LeftNav();
        DialogContent dc = new DialogContent();

        ln.myClick(ln.btnRegister);

        dc.mySendKeys(dc.firstName,Tools.faker.name().firstName());
        dc.mySendKeys(dc.lastName,Tools.faker.name().lastName());
        dc.mySendKeys(dc.adress,Tools.faker.address().streetAddress());
        dc.mySendKeys(dc.city,Tools.faker.address().city());
        dc.mySendKeys(dc.state,Tools.faker.address().state());
        dc.mySendKeys(dc.zioCode,Tools.faker.address().zipCode());
        dc.mySendKeys(dc.phone,Tools.faker.phoneNumber().phoneNumber());
        dc.mySendKeys(dc.ssn,Tools.faker.number().digits(9));

        // Esas hisse
        dc.mySendKeys(dc.username,lastUsername);
        dc.mySendKeys(dc.password,lastPassword);
        dc.mySendKeys(dc.confirmPassword,lastPassword);

        dc.myClick(dc.confirmRegister);

        System.out.println("username = " + lastUsername);
        System.out.println("password = " + lastPassword);
    }

}
