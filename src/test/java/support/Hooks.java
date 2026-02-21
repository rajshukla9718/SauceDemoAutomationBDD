package support;

import io.cucumber.java.*;
import utils.ExtentManager;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.OutputType;

public class Hooks {

    private static ExtentReports extent = ExtentManager.getExtent();
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    @Before
    public void setUp(Scenario scenario) {

        DriverFactory.initDriver();

        test.set(extent.createTest(scenario.getName()));
    }

    @After
    public void tearDown(Scenario scenario) {

        if (scenario.isFailed()) {

            TakesScreenshot ts =
                    (TakesScreenshot) DriverFactory.getDriver();

            byte[] screenshot =
                    ts.getScreenshotAs(OutputType.BYTES);

            scenario.attach(screenshot, "image/png", "Failure Screenshot");

            test.get().log(Status.FAIL, "Test Failed");

        } else {

            test.get().log(Status.PASS, "Test Passed");
        }

        DriverFactory.quitDriver();
        extent.flush();  // VERY IMPORTANT
    }
}