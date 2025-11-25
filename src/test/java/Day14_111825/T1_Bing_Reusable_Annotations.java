package Day14_111825;


import Reusable_Methods.Annotation_Methods;
import Reusable_Methods.Static_Methods_Logger;
import com.relevantcodes.extentreports.LogStatus;
import org.testng.annotations.Test;

import java.util.ArrayList;

public class T1_Bing_Reusable_Annotations extends Annotation_Methods {

@Test
public void getCoPilotInfo() throws InterruptedException {
//navigate to bing home
driver.navigate().to("https://www.bing.com");
Thread.sleep(2000);
//click on copilot icon
Static_Methods_Logger.clickMethod(driver,"//*[@class='customIcon']","Copilot Icon", logger);
//ArrayList to switch to the new tab
ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
driver.switchTo().window(tabs.get(1));

String result = Static_Methods_Logger.getTextMethod(driver,"//*[@class='text-xL']","Text Info",logger);
System.out.println("CoPilot info: " + result);
logger.log(LogStatus.INFO,"CoPilot info: " + result);

}//end of test 1

@Test(dependsOnMethods ="getCoPilotInfo")
public void sendMessageAndVerify() throws InterruptedException {
Static_Methods_Logger.sendKeysMethod(driver,"//*[@id='userInput']","Testing","Text Field",logger);
Thread.sleep(2000);
Static_Methods_Logger.clickMethod(driver,"//*[@data-testid='submit-button']","Send Button",logger);
Thread.sleep(2000);

String message = Static_Methods_Logger.getTextMethod(driver,"//*[@data-testid=‘date-divider’]","Message Text",logger);

System.out.println("Message info: " + message);
logger.log(LogStatus.INFO,"Message info: " + message);
}//end of test 2

}//end of class