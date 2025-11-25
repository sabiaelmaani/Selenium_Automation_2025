package Day11_111025;

import Reusable_Methods.Static_Methods;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class T2_Bing_Reusable {

    public static void main(String[] args) {
        //set up webdriver
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        //navigate to bing
        driver.navigate().to("https://www.bing.com");

        //call reusable click method to click on search field
        Static_Methods.clickMethod(driver, "//*[@name='q']", "Search Field");

        //call reusable sendkeys method to enter a keyword on search field
        Static_Methods.sendKeysMethod(driver, "//*[@name='q']", "Cars", "Search Field");


    }//end of main
}//end of class

