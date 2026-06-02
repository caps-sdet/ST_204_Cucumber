package Runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

@CucumberOptions(
        features = {"src/test/java/FeatureFiles"},
        glue = {"StepDefinitions"},
        plugin = {
                "pretty",
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
        }
)

public class _01_TestRunner extends AbstractTestNGCucumberTests { // Elave edilecek

        @Override
        @DataProvider (parallel = true)
        public Object[][] scenarios(){
                return super.scenarios();
        }
}
