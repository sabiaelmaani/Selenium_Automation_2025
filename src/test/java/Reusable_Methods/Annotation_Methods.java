package Reusable_Methods;


import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import java.lang.reflect.Method;

public class Annotation_Methods {
        //initialize all the global variables needed for the annotation methods
        public static WebDriver driver;
        public static ExtentReports reports; //this will create the report file
        public static ExtentTest logger; //this will define a test step and generate the logs under the test
        public static ChromeOptions options;


        @BeforeSuite
        public void setUpSuite(){
            options = new ChromeOptions();
            options.addArguments("start-maximized");
            options.addArguments("incognito");
            driver = new ChromeDriver(options);
            reports = new ExtentReports("src/html_report/Automation_Report.html",true);
        }

        @AfterSuite
        public void quitSuite(){
            driver.quit();
            //we need to end the logger/status for all tests
            reports.endTest(logger);
            //write everything to the report
            reports.flush();
        }
        @BeforeMethod
        public void captureTestName(Method methodName){
            //this method will capture the test name before every @Test annotation method
            logger = reports.startTest(methodName.getName());
        }
    }//end of class



