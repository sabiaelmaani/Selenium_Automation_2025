package Reusable_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;

public class Static_Methods {

    public static void clickMethod(WebDriver driver, String xpath, String elementName) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
            wait.until(ExpectedConditions.visibilityOfElementLocated(org.openqa.selenium.By.xpath(xpath))).click();
        } catch (Exception e) {
            System.out.println("Unable to click on " + elementName + " " + e);
        }


    }//end of click method


    public static void sendKeysMethod(WebDriver driver, String xpath, String userValue, String elementName) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
            wait.until(ExpectedConditions.visibilityOfElementLocated(org.openqa.selenium.By.xpath(xpath))).sendKeys(userValue);
        } catch (Exception e) {
            System.out.println("Unable to send keys on " + elementName + " " + e);
        }
    }//end of sendKeys method

    public static String getTextMethod(WebDriver driver, String xpath, String elementName) {
        String returnValue = "";
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
            returnValue = wait.until(ExpectedConditions.visibilityOfElementLocated(org.openqa.selenium.By.xpath(xpath))).getText();
        } catch (Exception e) {
            System.out.println("Unable to get text on " + elementName + " " + e);
        }
        return returnValue;
    }//end of getText method



    //Reusable method for chrome options + web driver setup
    public static WebDriver getDriver() {

        ChromeOptions options = new ChromeOptions();
        options.addArguments("start-maximized");
        options.addArguments("incognito");

        WebDriver driver  = new ChromeDriver(options);

        return driver;
    }//end of getDriver method

    //Reusable method for clicking on a Select dropdown by visible text
    public static void selectByVisibleText(WebDriver driver, String xpath, String visibleText, String elementName) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(org.openqa.selenium.By.xpath(xpath)));
            Select dDown = new Select(element);
            dDown.selectByVisibleText(visibleText);

        } catch (Exception e) {
            System.out.println("Unable to select by visible text on " + elementName + " " + e);
        }
    }//end of selectByVisibleText method

    //Reusable method for scroll into view using Javascript Executor

    public static void scrollByElement(WebDriver driver, String xpath, String elementName){
        //define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try{
            //initialize JavascriptExecutor
            JavascriptExecutor jse = (JavascriptExecutor) driver;
            WebElement element = driver.findElement(By.xpath(xpath));
            jse.executeScript("arguments[0].scrollIntoView(true);",element);
        } catch (Exception e) {
            System.out.println("Unable to scroll by element " + elementName + " " + e);
        }//end of try catch
    }//end of scroll by element method


    //Reusable method for switching tabs
    public static void switchTabs(WebDriver driver, int tab){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        try {
           ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
           driver.switchTo().window(tabs.get(tab));
       } catch (Exception e) {
            System.out.println("Unable to switch to tab");

        }//end of try catch
    }//end of switchTabs element

}//end of class
