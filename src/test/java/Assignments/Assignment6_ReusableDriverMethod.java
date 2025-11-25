package Assignments;

import Reusable_Methods.Static_Methods;
import org.openqa.selenium.WebDriver;

import java.util.ArrayList;

import static Reusable_Methods.Static_Methods.*;

public class Assignment6_ReusableDriverMethod {


    public static void main(String[] args) throws InterruptedException {
        // initialize the driver from the reusable method
        WebDriver driver = getDriver();
        // navigate to geico homepage

        //create an array list for login drop down policy types
        ArrayList <String> policyTypes = new ArrayList<>();
        policyTypes.add("Snowmobile");
        policyTypes.add("Motorcycle");
        policyTypes.add("Homeowners");

        for (int i = 0; i < policyTypes.size(); i++) {

            driver.navigate().to("https://www.geico.com");

            // click on login button
            clickMethod(driver, "//*[text()='Log In']", "loginButton");

            //select the policy type from login dropdown by visible text
            selectByVisibleText(driver, "//*[@id='manage_select']", policyTypes.get(i), "policyTypeDropdown");

            //click on login button
            clickMethod(driver, "//*[@id='manageSubmit']", "loginButton");

            System.out.println("Successfully attempted to login with policy type: " + policyTypes.get(i));

        }//end of for loop

        //quit the driver
        Thread.sleep(3000);
        driver.quit();

    }//end of main
}//end of class
