package TestRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features= {"C:\\Cucumber\\Features\\SwaglabMultipleData.feature"},
		glue= {"StepDefinationFile"},
		tags= "@smoke", //"@regression",   
		dryRun = false,
		monochrome = true,
		plugin = {
				"pretty",
				"html:target/cucumber-reports/Htmlreportstag.html",
				"json:target/cucumber-reports/Jsonreportstag.json"
		}
		)

public class TagRunnerTestRunner  extends AbstractTestNGCucumberTests {

}
