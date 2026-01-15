package testRunner;

import org.junit.runner.RunWith;

import cucumber.api.CucumberOptions;
import cucumber.api.junit.Cucumber;
import cucumber.api.testng.AbstractTestNGCucumberTests;

@RunWith(Cucumber.class)
@CucumberOptions(dryRun = false,features = {"./featureFiles/OrangeHrm.feature"},monochrome = true,
glue = {"stepDefination"},tags = {"@LoginwithValid not, @Multipledata"},
plugin = {"pretty","html:target/reports/cucumber"})
public class AdminLogin extends AbstractTestNGCucumberTests{

}
