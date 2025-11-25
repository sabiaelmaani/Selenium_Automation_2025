package Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment2 {
    public static void main(String[] args) throws InterruptedException {
        //setup webdriver
        WebDriver driver = new ChromeDriver();

        //navigate to brave.com
        driver.navigate().to("https://search.brave.com");

        Thread.sleep(2000);

        //maximize the window
        driver.manage().window().maximize();

        Thread.sleep(2000);

        //enter the text into the search field
        driver.findElement(By.xpath("//*[@name='q']")).sendKeys("sushi restaurants");

        //click search button
        driver.findElement(By.xpath("//*[@id='submit-button']")).click();
        Thread.sleep(2000);
        //put results into a String variable and split it
        String result = driver.findElement(By.xpath("//*[@id='info-banners']")).getText();
        String[] arrayResult = result.split(" ");

        //extract the location and print it
        System.out.println("my search location is " + arrayResult[3]);
        Thread.sleep(2000);

        //quit driver
        driver.quit();

    }//end of main
}//end of class
