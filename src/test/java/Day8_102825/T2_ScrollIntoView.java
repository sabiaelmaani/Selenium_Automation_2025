package Day8_102825;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class T2_ScrollIntoView {
    public static void main(String[] args) throws InterruptedException {
        // set up chromedriver
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // navigate to mortgage calculator
        driver.navigate().to("https://www.mortgagecalculator.org");

        //wait a few seconds
        Thread.sleep(2000);

        //call the scroll method
        JavascriptExecutor jse = (JavascriptExecutor) driver;

        //scroll by view loan breakdown to see the entire calculator section
        WebElement viewLoan = driver.findElement(By.xpath("//*[@id='toggle_pie']"));
        jse.executeScript("arguments[0].scrollIntoView(true);",viewLoan);

        //wait a few seconds
        Thread.sleep(2000);

        //scroll by mortgage calculator text to go back to the top of the page
        WebElement mlCalcText = driver.findElements(By.xpath("//*[text()='Mortgage Calculator']")).get(1);
        jse.executeScript("arguments[0].scrollIntoView(true);",mlCalcText);

        //wait a few seconds
        Thread.sleep(2000);

        //quit the driver
        driver.quit();
    }
}
