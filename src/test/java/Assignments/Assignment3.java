package Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import java.util.ArrayList;

public class Assignment3 {

    public static void main(String[] args) throws InterruptedException {
        //Create an arraylist to store 3 different doctors specialties
        ArrayList<String> doctors = new ArrayList<String>();
        doctors.add("Pediatrician");
        doctors.add("Cardiologist");
        doctors.add("Dermatologist");

        //set up chrome options object and add options to Maximize and Incognito
        ChromeOptions options = new ChromeOptions();
        options.addArguments("incognito");
        options.addArguments("start-maximized");
        //add headless and keep it commented out for now
        //options.addArguments("headless");
        //define the webdriver
        WebDriver driver = new ChromeDriver(options);

        //using loop iterate through the following test steps multiple times
        for (int i = 0; i < doctors.size(); i++) {

            //navigate to https://www.webmd.com/
            driver.navigate().to("https://www.webmd.com/");

            //capture the tab title for the main page and verify it against expected title
            String expectedTitle = "WebMD - Better information. Better health.";
            String actualTitle = driver.getTitle();

            if (actualTitle.equals(expectedTitle)) {
                System.out.println("Title matches for main page. Test Passed");
            } else {
                System.out.println("Title doesn't match for main page. Test Failed");
            }//end of if else

            //wait a few seconds
            Thread.sleep(3000);

            //click on "Find a Doctor" from the top menu bars
            driver.findElement(By.xpath("//*[text()='Find a Doctor']")).click();

            //A drop down will appear and click on "View All"
            driver.findElements(By.xpath("//*[text()=' View All ']")).get(0).click();

            //wait a few seconds
            Thread.sleep(3000);

            //Enter your array value for doctors on search field one by one
            driver.findElement(By.xpath("//*[@id='searchkeywords_desktop']")).sendKeys(doctors.get(i));

            //click on search button
            driver.findElement(By.xpath("//*[text()='Search']")).click();

            //wait a few seconds
            Thread.sleep(5000);

            //capture the search result and store it in a String variable
            String searchResult = driver.findElement(By.xpath("//*[@class='count-txt']")).getText();

            //split the search results and print out only the search number
            String[] arrayResult = searchResult.split(" ");
            System.out.println("My search number for " + doctors.get(i) + " is " + arrayResult[0]);


        }//end of for loop

        //quit the driver
        driver.quit();

    }//end of main

}//end of class
