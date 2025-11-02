package runnerFile;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

//Annotation to configure Cucumber
	@CucumberOptions(
	    features = "src/test/resources/SwagFeatures/SwagLoginPage.feature",    // Path of feature files
	    glue = {"stepDefinitions"},                     // Path of step definition package
	    plugin = {   "pretty",                           // Prints steps in console
	        "html:target/cucumber-reports.html",        // Generates HTML report
	         },
	    monochrome = true                             // Makes console output readable
	    
	)
	
public class SwagRunnerValidInValid  extends AbstractTestNGCucumberTests
{

}
