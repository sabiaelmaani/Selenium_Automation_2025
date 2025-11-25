package Day8_102825;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class T1_ScrollByPixels {

    public static void main(String[] args) throws InterruptedException {
        // set up chromedriver
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // navigate to bing
        driver.navigate().to("https://www.bing.com");

        //wait a few seconds
        Thread.sleep(2000);

        //call the scroll method
        JavascriptExecutor jse = (JavascriptExecutor) driver;

        //wait a few
        Thread.sleep(2000);

        //scroll towards the bottom of the page with 400 pixels
        jse.executeScript("window.scrollBy(0,400)");

        //wait a few seconds
        Thread.sleep(2000);
        jse.executeScript("scroll(0,-400)");

        //wait a few seconds
        Thread.sleep(2000);

        //quit the driver
        driver.quit();

    }//end of main

}//end of class
