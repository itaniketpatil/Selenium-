package TestRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features= {"C:\\Cucumber\\Features\\SwaglabMultipleData.feature"},
		glue= {"StepDefinationFile"},
		dryRun = false,
		monochrome = true,
		plugin = {
				"pretty",
				"html:target/cucumber-reports/Htmlreports.html",
				"json:target/cucumber-reports/Jsonreports.json"
		}
		)



public class SwaglabMultipleData extends AbstractTestNGCucumberTests{

}
