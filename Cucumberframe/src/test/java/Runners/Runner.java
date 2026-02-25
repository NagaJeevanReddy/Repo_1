package Runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/Resources/Features",
        glue = {"LoginPageStepDefinations"},
        plugin = {"pretty", "html:target/cucumber-report.html"},
        monochrome = true
)
public class Runner {

}