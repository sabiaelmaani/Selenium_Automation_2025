package Day6_102125;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class T4_FindElements {

    public static void main(String[] args) throws InterruptedException {
        //initialize chrome options object
        ChromeOptions options = new ChromeOptions();
        //add maximize argument to chrome options
        options.addArguments("start-maximized");
        //add incognito argument to chrome options
        options.addArguments("incognito");
        //add headless argument to chrome options
//        options.addArguments("headless"); //uncomment this line to run in headless mode


        //define webdriver with chrome options
        WebDriver driver = new ChromeDriver(options);

        //navigate to UHC homepage
        System.out.println("Navigating to UHC homepage");
        driver.navigate().to("https://www.uhc.com");

        //wait 3 seconds
        Thread.sleep(3000);

        //click on shop insurance link
        driver.findElement(org.openqa.selenium.By.xpath("//*[text()='Shop insurance']")).click();

        //wait 2 seconds
        Thread.sleep(2000);

        //click on Health insurance plans link
        driver.findElements(By.xpath("//*[text()='Health insurance plans']")).get(2).click();

        //quit the driver
        driver.quit();

    }//end of main
}//end of class

