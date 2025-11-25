package Day3_101325;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class T3_WebDriver {

    public static void main(String[] args) throws InterruptedException {
        //set up your webdriver to use a specific browser you want
        WebDriver driver = new ChromeDriver();

        //step 2: Navigate to a url to open your browser
        driver.navigate().to("https://www.google.com/");

        //step 3: maximize the browser/driver
        driver.manage().window().maximize();

        //wait 2 seconds before closing
        Thread.sleep(2000);

        //step 4: close the browser/driver
        driver.close();

    }//end of main
}//end of class


