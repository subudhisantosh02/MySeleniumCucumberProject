package testRunner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
		
	features = {"./Features/Customers.feature", "./Features/Login.feature"},
    glue = "stepDefinitions",
    dryRun = false,
    monochrome = true,
    plugin = {
        "pretty",
        "summary",
        "html:target/cucumber-html-report.html",
        "json:target/cucumber.json",
        "junit:target/cucumber.xml"
    },
     // tags = "@sanity or @regression"
   // tags = "@sanity and @regression"
   tags = "@sanity and not @regression"
)
public class TestRunner {
}
