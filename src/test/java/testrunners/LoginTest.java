package testrunners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions
(
	features = "FeatureFiles/Login.feature",glue = "stepdefinitions",
	dryRun =false,plugin = {"pretty","html:TestReports/LoginReport.html"},
	tags = "@tag1"
)
public class LoginTest extends AbstractTestNGCucumberTests 
{
	
}
