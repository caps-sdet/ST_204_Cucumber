package StepDefinitions;

import Utilities.GWD;
import Utilities.Tools;
import io.cucumber.java.After;

import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class Hooks { // Sancaqlama

    @After
    public void after(Scenario scenario){
        // Eger ssenari addimlarinda FAIL olarsa - > Screenshot
        // ve bunu da Reporta elave tmek lazim

        if (scenario.isFailed()){   // eger Fail olarsa

            TakesScreenshot ts = (TakesScreenshot) GWD.getDriver();
            byte[] screenshot = ts.getScreenshotAs(OutputType.BYTES);

           // Extent adaptorda bunu reporta elave et
            scenario.attach(screenshot,"image/png","Failure_Screenshot");

        }

        Tools.wait(3);
        GWD.quitDriver();
        System.out.println("Driverden cixish edildi");
    }

    @Before
    public void before(){
        String browser = System.getProperty("browser","chrome");
        GWD.setBrowser(browser);
    }
}
