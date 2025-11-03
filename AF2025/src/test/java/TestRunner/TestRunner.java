package TestRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

@CucumberOptions(
		dryRun=false,
    features = "src/test/resources/features", // Path to your feature files
    glue = {"StepDefinations","Hooks"},// Package where step definitions are stored
    plugin = {
            "pretty",
            "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm",
      
    		 "rerun:target/failed_scenarios.txt"}// For reports
    //tags = "@SmokeTest" // Optional: run scenarios with specific tags
  
)

public class TestRunner extends AbstractTestNGCucumberTests {
	@Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }

}
