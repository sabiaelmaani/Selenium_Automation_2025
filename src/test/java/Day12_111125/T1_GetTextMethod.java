package Day12_111125;

import Reusable_Methods.Static_Methods;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class T1_GetTextMethod {
    public static void main(String[] args) {
        //setup the webdriver
        ChromeOptions options = new ChromeOptions();
        options.addArguments("start-maximized");
        options.addArguments("incognito");
        WebDriver driver = new ChromeDriver(options);


        //navigate to aol homepage
        driver.navigate().to("https://www.aol.com");

        //enter keyword car on search field
        Static_Methods.sendKeysMethod(driver, "//*[@name='q']", "Cars", "Search Field");

        //click on search icon
        Static_Methods.clickMethod(driver, "//*[@name='submitIcon']", "Search Icon");

        //capture and print the search resutls
        String result = Static_Methods.getTextMethod(driver, "//*[@class='dd fst lst']", "Search Results");
        String[] arrayResults = result.split(" ");
        System.out.println("My search number is " + arrayResults[1]);

    }//end of main
}//end of class
