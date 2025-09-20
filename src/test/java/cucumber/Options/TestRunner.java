package cucumber.Options;


import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = {"src/test/java/features/placeValidations.feature"},
                    glue = {"stepDefinitions"} //tags = "@AddPlace"
)
public class TestRunner extends AbstractTestNGCucumberTests {
}
