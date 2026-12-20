package TestRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


//@RunWith(Cucumber.class)
@CucumberOptions(
		features= {"C:\\Cucumber\\Features\\SwagLab.feature"},
		glue= {"StepDefinationFile"}
		)

public class SwagLabTestRunner extends AbstractTestNGCucumberTests{

}
