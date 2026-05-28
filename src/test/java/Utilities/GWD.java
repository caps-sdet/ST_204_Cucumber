package Utilities;

import com.github.javafaker.Faker;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class GWD { // GWD -> General web driver

    public static WebDriver driver;

    public static WebDriver getDriver(){

        if (driver==null){ // Eger hec driver yaradilmayibsa yenisini yarat
            driver = new ChromeDriver();
            try {
                Thread.sleep(3000);
            }catch (InterruptedException e){
                throw new RuntimeException(e);
            }
            driver.manage().window().maximize();
            driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
        }

        return driver;
    }

    public static void quitDriver(){
        if (driver!=null){ // Eger driver yaradilibsa ve ishleyirse oradan quit etsin deye
            driver.quit();
            driver=null;
        }
    }

}
