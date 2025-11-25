package Day8_102825;


import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;

public class T3_SwitchToTabs {
        public static void main(String[] args) throws InterruptedException {

            WebDriver driver = new ChromeDriver();
            driver.manage().window().maximize();

            //navigate to bing home page
            driver.navigate().to("https://www.fideliscare.org");

            //wait a couple of seconds
            Thread.sleep(2000);

            //click on Shop For a plan
            driver.findElements(By.xpath("//*[text()='Shop For a Plan']")).get(0).click();
            //click on first Shop for a plan
            Thread.sleep(2000);
            driver.findElements(By.xpath("//*[text()='Shop for a Plan']")).get(0).click();

            //you must scroll to the element to click on search which will open a new window

            //Use scroll by pixels to scroll down the page/Scroll into view
            JavascriptExecutor jse = (JavascriptExecutor) driver;
            jse.executeScript("scroll(0,400);");
//scroll by text before the search link
            WebElement element = driver.findElement(By.xpath("//*[contains(text(),'Search for a medical professional')]"));
            jse.executeScript("arguments[0].scrollIntoView(true);", element);

            //click on Search link
            driver.findElements(By.xpath("//*[contains(text(),'Search')]")).get(5).click();

            //store your tabs into an array list
            ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
            //switch to tab 2
            driver.switchTo().window(tabs.get(1));

            //enter a zip code in the search field of tab 2
            driver.findElement(By.xpath("//*[@id='searchLocation']")).sendKeys("11218");

        }//end of main
    }//end of class




