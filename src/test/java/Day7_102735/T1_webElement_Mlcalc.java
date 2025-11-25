package Day7_102735;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class T1_webElement_Mlcalc {

    public static void main(String[] args) throws InterruptedException {
        //set up chromeoptions to maximized and incognito mode
        ChromeOptions options = new ChromeOptions();
        options.addArguments("start-maximized");
        options.addArguments("incognito");
        WebDriver driver = new ChromeDriver();

        //navigate to mlcalc
        driver.navigate().to("https://www.mlcalc.com");

        //wait a few seconds
        Thread.sleep(2000);

        //clear and then enter a new purchase price
        WebElement pPrice = driver.findElement(By.xpath("//*[@id='ma']"));

        //clear the existing price
        pPrice.clear();

        //enter a new price
        pPrice.sendKeys("450000");

        //wait a few seconds
        Thread.sleep(2000);

        //quit the driver
        driver.quit();

    }//end of main
}//end of class
