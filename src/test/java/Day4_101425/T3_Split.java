package Day4_101425;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;

public class T3_Split {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();

        driver.navigate().to("https://www.bing.com");
        Thread.sleep(2000);

        driver.findElement(By.xpath("//*[@name='q']")).sendKeys("cricket");
        Thread.sleep(2000);

        driver.findElement(By.xpath("//*[@id='search_icon']")).click();
        Thread.sleep(2000);

        String result = driver.findElement(By.xpath("//*[@id='b_tween_searchResults']")).getText();
        System.out.println("the result is " + result);

        String[] arrayMessage = result.split(" ");

        System.out.println("The search number is " + arrayMessage[1]);

        driver.quit();
    }//end of main
}//end of main
