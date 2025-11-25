package Day4_101425;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class T1_Relative_Xpath {
    public static void main(String[] args) throws InterruptedException {

        //initialize and define the webdriver
        WebDriver driver = new ChromeDriver();

        //navigate to bing website
        driver.navigate().to("https://www.bing.com/");
        driver.manage().window().maximize();
        Thread.sleep(3000);

        //enter a keyword "sports" on the search field
        driver.findElement(By.xpath("//*[@name='q']")).sendKeys("sports");
        Thread.sleep(3000);

        driver.findElement(By.xpath("//*[@id='search_icon']")).click();

        Thread.sleep(3000);
        driver.quit();
    }//end of main
}//end of class
