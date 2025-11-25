package Day12_111125;

import Reusable_Methods.Static_Methods;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import java.util.ArrayList;

public class T2_TestNG_Annotations {

    //declare the global variables outside the methods so that it can be reusable with other annotation methods
    WebDriver driver;

    @BeforeSuite
    public void setUpDriver(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }//end of setUpDriver

    @AfterSuite
    public void quitDriver(){
        driver.quit();
    }//end of quitDriver

    @Test(priority = 1)
    public void TC1_BingSearchTest(){
        //navigate to bing home
        driver.navigate().to("https://www.bing.com");
        //enter cars on search field
        Static_Methods.sendKeysMethod(driver,"//*[@name='q']","Cars","Search Field");
        //click on search icon
        Static_Methods.clickMethod(driver,"//*[@id='search_icon']","Search Icon");
    }//end of test 1

    @Test(priority = 2)
    public void TC2_CaptureCoPilotInfo(){
        //navigate to bing home
        driver.navigate().to("https://www.bing.com");
        //click on copilot icon
        Static_Methods.clickMethod(driver,"//*[@class='customIcon']","CoPilot Icon");
        //capture and print the copilot info
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(1));
        String result = Static_Methods.getTextMethod(driver,"//*[@class='text-xl']","CoPilot Info");
        System.out.println("CoPilot info: " + result);
    }//end of test 2

}
