package ActionItem_TestSuiteXml;

import Reusable_Methods.Annotation_Methods;
import com.relevantcodes.extentreports.LogStatus;
import org.testng.annotations.Test;

import static Reusable_Methods.Static_Methods_Logger.*;

public class TC2_uhcNoCoverageAvailable extends Annotation_Methods {

    @Test(priority = 1)
    public void uhcNoCoverageAvailable() throws InterruptedException {
        //navigate to UHC home
        driver.navigate().to("https://www.uhc.com");
        //click on "Individual & Families" tab
        clickMethod(driver,"//*[@id='InF-3']","Individual & Families Tab", logger);
        //click on shop aca plans
        clickMethod(driver,"//*[text()='Shop ACA plans']","Shop ACA Plans Button", logger);

        sendKeysMethod(driver,"//*[@name='zip_code']","25405","Zipcode Search Field", logger);
        //click on find your plan options
        clickMethod(driver,"//*[contains(text(),'Find your plan options')]","Find your plan options button", logger);

        //validate no coverage available message
        String noCoverageMessage = getTextMethod(driver, "//*[@class='planFinderModal__header']","No coverage available message", logger);
        if(noCoverageMessage.contains("UnitedHealthcare Individual & Family ACA plans are not available in your area.")) {
            System.out.println("Message displayed: " + noCoverageMessage);
            logger.log(LogStatus.PASS, "Message displayed: " + noCoverageMessage);
        } else {
            System.out.println("Message did not display as expected.");
            logger.log(LogStatus.FAIL, "No coverage available message NOT displayed.");
        }
    }//end of test 1

    @Test (priority = 2)
    public void uhcFindADoctor() throws InterruptedException {
        //navigate to UHC home
        driver.navigate().to("https://www.uhc.com");
        //click on "Find a Doctor" tab
        clickMethod(driver,"//*[text()='Find a doctor']","Find a Doctor button", logger);
        //click on search as a guest button
        clickMethod(driver,"//*[text()='Search as a guest']","Search as a Guest Button", logger);

        //click on vision directory icon
        clickMethod(driver,"//*[@data-test-id='VisionDirectory']","Vision Directory Icon", logger);
        //click on medicare icon
        clickMethod(driver,"//*[@data-test-id='MedicarePlans']","Medicare Icon", logger);
        //click on people
        clickMethod(driver,"//*[@data-test-id='People']","People Icon", logger);

        //capture and print the first result
        String result = getTextMethod(driver, "//*[@class='outer-container section providerSearchContent']","provider information", logger);
        System.out.println("The first provider in your area is \n" + result);
        logger.log(LogStatus.INFO, "The first provider listed is " + result);
    }//end of test 2

}//end of class
