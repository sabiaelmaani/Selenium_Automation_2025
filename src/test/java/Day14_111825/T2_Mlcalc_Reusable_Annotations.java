package Day14_111825;

import Reusable_Methods.Annotation_Methods;
import Reusable_Methods.Static_Methods_Logger;
import com.relevantcodes.extentreports.LogStatus;
import org.testng.annotations.Test;

import static Reusable_Methods.Annotation_Methods.driver;

public class T2_Mlcalc_Reusable_Annotations extends Annotation_Methods {

    @Test
    public void calculateMonthlyPayment(){
        //navigate to mlcalc home
        driver.navigate().to("https://www.mlcalc.com");
        //enter purchase price
        Static_Methods_Logger.sendKeysMethod(driver,"//*[@id='ma']","450000","Purchase Price Field",logger);
        //enter down payment
        Static_Methods_Logger.sendKeysMethod(driver,"//*[@id='dp']","90000","Down Payment Field",logger);
        //click on calculate
        Static_Methods_Logger.clickMethod(driver,"//*[@value='Calculate']","Calculate Button",logger);
        //capture monthly payment
        String monthlyPayment = Static_Methods_Logger.getTextMethod(driver,"//*[@class='bigtext']","Monthly Payment Text",logger);
        System.out.println("Monthly Payment is: " + monthlyPayment);
        logger.log(LogStatus.INFO,"Monthly Payment is: " + monthlyPayment);

    }//end of test

}//end of class


