package testrunners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions
(
	features = "FeatureFiles/UserReg.feature",
	glue = "stepdefinitions",
	dryRun = false,
	plugin = {"pretty","html:TestReports/UserRegReport.html"}
)
public class UserRegTest extends AbstractTestNGCucumberTests 
{

}
