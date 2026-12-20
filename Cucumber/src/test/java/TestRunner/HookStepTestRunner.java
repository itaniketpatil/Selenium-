package TestRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;



@CucumberOptions(
		features= {"C:\\Cucumber\\src\\test\\java\\StepDefinationFile\\HookStep.java"},
		glue= {"StepDefinationFile"},
		dryRun = false,
		monochrome = true,
		plugin = {
				"pretty",
				"html:target/cucumber-reports/Hooks.html"
		}
		)

public class HookStepTestRunner extends AbstractTestNGCucumberTests {

	


	
	
}
