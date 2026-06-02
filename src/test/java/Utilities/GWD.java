package Utilities;

import com.github.javafaker.Faker;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.time.Duration;

public class GWD { // GWD -> General web driver

    public static WebDriver driver;

    // Her thread-in oz oz driveri olsun
    public static ThreadLocal<WebDriver> threadDriver = new ThreadLocal<>();

    // Her thread-daki driverin da oz browser secimi olsun (chrome/safari/firefox)
    public static ThreadLocal<String> threadBrowserName = new ThreadLocal<>();

    public static WebDriver getDriver(){

//        if (driver==null){ // Eger hec driver yaradilmayibsa yenisini yarat
//            driver = new ChromeDriver();
//            try {
//                Thread.sleep(3000);
//            }catch (InterruptedException e){
//                throw new RuntimeException(e);
//            }
//            driver.manage().window().maximize();
//            driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
//        }
//        return driver;

        if (threadBrowserName.get() == null){
            threadBrowserName.set("chrome");
        }
        if (threadDriver.get()==null){
            switch (threadBrowserName.get().toLowerCase()){
                case "firefox": threadDriver.set(new FirefoxDriver()); break;
                case "edge": threadDriver.set(new EdgeDriver()); break;
                default: threadDriver.set(new ChromeDriver()); break;
            }
            Tools.wait(3);
            threadDriver.get().manage().window().maximize();
            threadDriver.get().manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
        }
        return threadDriver.get();
    }

    public static void quitDriver(){
//        if (driver!=null){ // Eger driver yaradilibsa ve ishleyirse oradan quit etsin deye
//            driver.quit();
//            driver=null;
//        }

        if (threadDriver.get()!=null){ // Eger driver yaradilibsa ve ishleyirse oradan quit etsin deye
            threadDriver.get().quit();
            threadDriver.remove();
        }
    }

    public static void setBrowser(String browserName){
        threadBrowserName.set(browserName);
    }

}
