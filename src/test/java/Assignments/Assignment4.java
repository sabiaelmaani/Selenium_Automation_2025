package Assignments;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.ArrayList;

public class Assignment4 {
    public static void main(String[] args) throws InterruptedException {

        //create an ArrayList to store three different zipcodes as strings
        ArrayList<String> zipcodes = new ArrayList<String>();
        zipcodes.add("11218");
        zipcodes.add("10003");
        zipcodes.add("11226");

        //use chrome options to start maximize and incognito mode
        ChromeOptions options = new ChromeOptions();
        options.addArguments("start-maximized");
        options.addArguments("incognito");

        //define and initiate webdriver
        WebDriver driver = new ChromeDriver(options);
        //using a for/while loop iterate through the following test steps multiple times

            // Navigate to https://www.weightwatchers.com/us/
            for (int i = 0; i < zipcodes.size(); i++) {

                driver.navigate().to("https://www.weightwatchers.com/us/");

                //wait a few seconds
                Thread.sleep(2000);

                //Click on find a workshop link on top right side of the page
                driver.findElements(org.openqa.selenium.By.xpath("//*[text()='Find a Workshop']")).get(0).click();

                //wait a few seconds
                Thread.sleep(2000);

                //click on "in-person" link
                driver.findElement(org.openqa.selenium.By.xpath("//*[text()='In-Person']")).click();

                //wait a few seconds
                Thread.sleep(2000);

                //clear the search field and enter the zipcode from the arraylist
                //use WebElement to store the search field and then use .clear and .sendkeys to enter the zipcode
                WebElement searchBox = driver.findElement(org.openqa.selenium.By.xpath("//*[@id='location-search']"));
                searchBox.clear();
                searchBox.sendKeys(zipcodes.get(i));

                //click on the search arrow button
                driver.findElement(org.openqa.selenium.By.xpath("//*[@id='location-search-cta']")).click();

                //wait a few seconds
                Thread.sleep(3000);

                //use JSE executor to scroll down to the studio links
                JavascriptExecutor jse = (JavascriptExecutor) driver;

                //store the links with common property as an ArrayList of WebElements and then click on the first studio link
                ArrayList<WebElement> studios = new ArrayList<>(driver.findElements(org.openqa.selenium.By.xpath("//*[@class='container-k2b9Z']")));

                //scroll down to the first studio link
                jse.executeScript("arguments[0].scrollIntoView(true);", studios.get(0));

                //wait a few seconds
                Thread.sleep(2000);

                //click on the first studio link
                studios.get(0).click();

                //capture the entire address on a variable and print out the address
                WebElement address = driver.findElement(org.openqa.selenium.By.xpath("//*[@class='address-FnT8k']"));

                //print the address
                System.out.println("The address for zipcode " + zipcodes.get(i) + " is: " + address.getText());

                //scroll into view using contains text for "Upcoming In-Person Workshops"
                WebElement schedule = driver.findElement(org.openqa.selenium.By.xpath("//*[contains(text(),'Upcoming In-Person Workshops')]"));
                jse.executeScript("arguments[0].scrollIntoView(true);", schedule);

                //wait a few seconds
                Thread.sleep(2000);

                //capture the entire table and print out the table but add an extra line break for better readability
                WebElement table = driver.findElement(org.openqa.selenium.By.xpath("//*[@class='scheduleContainerMobile-ps6Rm']"));
                System.out.println("The upcoming schedule for zipcode " + zipcodes.get(i) + " is: \n" + table.getText() + "\n");

            }//end of for loop

        //quit the driver
        driver.quit();

    }//end of main

}//end of class
