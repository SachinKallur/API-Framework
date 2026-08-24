package cucumber.Options;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features = "src/test/java/features", plugin = "json:target/jsonReports/cucumber-report.json", tags = "@DeletePlace", glue = {
		"stepDefinations" })
//tags = "@DeletePlace"
public class TestRunner {

}

// giving tags so that this test runner file will check is there any tags defined so that it will run only that particular test case and ignore the other ones
