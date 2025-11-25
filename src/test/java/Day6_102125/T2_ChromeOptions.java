package Day6_102125;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class T2_ChromeOptions {
    public static void main(String[] args) {
        //ChromeOptions is a class that allows us to set various properties for the Chrome browser before initiating the WebDriver

        //initialize ChromeOptions object
        ChromeOptions options = new ChromeOptions();
        //add maximize argument to chrome options
        options.addArguments("start-maximized");
        //add incognito argument to chrome options
        options.addArguments("incognito");
        //add headless argument to chrome options
        options.addArguments("headless"); //uncomment this line to run in headless mode

        //define the webdriver with ChromeOptions
        WebDriver driver = new ChromeDriver(options);

        //navigate to bing home page
        System.out.println("Navigating to Bing home page");
        driver.navigate().to("https://www.bing.com");

        //quit driver session
        driver.quit();

    }//end of main
}//end of class
