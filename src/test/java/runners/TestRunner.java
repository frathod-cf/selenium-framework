package runners;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import utils.ExcelUtil;

@CucumberOptions(
    features = "src/test/resources/features",
    glue = {"stepdefinitions", "hooks"},
    plugin = {"pretty"},
    monochrome = true
)
@Test(retryAnalyzer = utils.RetryAnalyzer.class)

public class TestRunner extends AbstractTestNGCucumberTests {

    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }

    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {
        return ExcelUtil.getTestData(
            "src/test/resources/testdata/LoginData.xlsx",
            "Sheet1"
        );
    }
}