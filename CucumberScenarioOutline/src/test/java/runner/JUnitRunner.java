package runner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import stepdefinitions.LoginforDemoblaze;

@RunWith(Cucumber.class)
@CucumberOptions(plugin="pretty",
                 features="src/test/resources/com/features/LoginforDemoBlaze.feature",
                 tags="@ValidInput",glue="stepdefinitions")
public interface JUnitRunner {
	

}
