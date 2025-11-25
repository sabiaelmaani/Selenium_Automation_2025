package ActionItem_TestSuiteXml;

import Reusable_Methods.Annotation_Methods;
import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import java.util.List;

import static Reusable_Methods.Static_Methods_Logger.*;

public class TC1_UHCPlanByZipcode extends Annotation_Methods {

    WebElement popup;

    //test case for looking up ACH plan by zipcode on UHC website
    @Test(priority = 1)
    public void UHCPlanByZipcode() throws InterruptedException {
        //navigate to UHC home
        driver.navigate().to("https://www.uhc.com");
        //click on "Individual & Families" tab
        clickMethod(driver,"//*[contains(text(), 'Individual & family')]","Individual & Families Tab", logger);
        //enter zipcode on the search field
        sendKeysMethod(driver,"//*[@id='zip-code']","11218","Zipcode Search Field", logger);

        //click no for "Share your opinion" popup if it appears
        handlePopup(driver, "NO", "Share your opinion popup", logger);
        //click on find plans near me
        clickMethod(driver,"//*[contains(text(), 'Find plans near me')]","Find Plans Near Me Button", logger);
        //click on Shop ACA plans near me
        clickMethod(driver,"//*[@aria-label='Shop ACA plans near me']","Shop ACA Plans Near Me Button", logger);

        Thread.sleep(2000);

        //if share your opinion popup appears then use handlepopup method to close it
        handlePopup(driver, "NO", "Share your opinion popup", logger);

        //click no radio button for financial assistance
        clickMethod(driver,"//*[contains(text(), 'No, show me')]","No Radio Button for Financial Assistance", logger);

        List<WebElement> frames = driver.findElements(By.tagName("iframe"));
        System.out.println("Total number of frames on the page: " + frames.size());
        //switch to the iframe that contains continue button
        driver.switchTo().frame(0);
        //click on continue button
        clickMethodByIndex(driver,"//*[contains(text(),'Continue']",1,"Continue Button", logger);
        //if save your progress popup appears then use handlepopup method to cancel it


        handlePopup(driver, "Cancel", "Save your progress popup", logger);

    }//end of test

}//end of class
