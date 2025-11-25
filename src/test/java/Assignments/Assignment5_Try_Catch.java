package Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;

public class Assignment5_Try_Catch {
    public static void main(String[] args) throws InterruptedException {

//        ChromeOptions options = new ChromeOptions();
//        options.addArguments("start-maximized");
//        options.addArguments("incognito");

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        ArrayList <String> product = new ArrayList<>();
        product.add("Homeowners");
        product.add("Renters");

        ArrayList <String> zipCode = new ArrayList<>();
        zipCode.add("10001");
        zipCode.add("29021");


        //loop through the following steps using the data in the array lists using try and catch

        for (int i = 0; i < zipCode.size(); i++) {

                //navigate to statefarm.com website
                driver.navigate().to("https://www.statefarm.com");

                //add the rest of the steps here using the array list data
                //click on "get a quote" link
                try {
                    driver.findElement(By.xpath("//*[contains(text(),'Get a Quote')]")).click();
                } catch (Exception e) {
                    System.out.println("Unable to click on 'Get a Quote' " + e);
                }//end of try catch

                Thread.sleep(2000);

                //select homeowners from drop down menu using Select command and choosing by visible text
                try {
                    WebElement dropDown = driver.findElement(By.xpath("//*[@name='productName']"));
                    Select pDropdown = new Select(dropDown);
                    pDropdown.selectByVisibleText(product.get(i));
                } catch (Exception e) {
                    System.out.println("Unable to select Homeowners from drop down " + e);
                }//end of try catch

                //enter zip code
                try {
                    WebElement zip = driver.findElement(By.xpath("//*[@name='zipCode']"));
                    zip.clear();
                    zip.sendKeys(zipCode.get(i));
                } catch (Exception e) {
                    System.out.println("Unable to enter zip code " + e);
                }//end of try catch

                Thread.sleep(2000);

                //click enter key and use .submit()
                try {
                    WebElement enter = driver.findElement(By.xpath("//*[contains(@id,'main-zip-code')]"));
                    enter.submit();
                } catch (Exception e) {
                    System.out.println("Unable to submit zip code " + e);
                }//end of try catch
            Thread.sleep(5000);
                //enter Address in Address field
//            try {
//                WebElement address = driver.findElement(By.xpath("//*[@id='insuredStreet1-id']"));
//                address.clear();
//                address.sendKeys(streetAdd.get(i));
//            } catch (Exception e) {
//                System.out.println("Unable to enter street address " + e);
//            }//end of try catch
//
//                //enter policy start date
//            try {
//                WebElement startDate = driver.findElement(By.xpath("//*[@id='policyStartDate-id']"));
//                startDate.clear();
//                startDate.sendKeys(policyStart.get(i));
//            } catch (Exception e) {
//                System.out.println("Unable to enter policy start date " + e);
//            }//end of try catch
//
//            Thread.sleep(2000);
//            //click continue button
//            try {
//                driver.findElement(By.xpath("//*[@type='continue']")).click();
//            } catch (Exception e) {
//                System.out.println("Unable to click on Continue button " + e);
//            }//end of try catch

            }//end of for loop
        driver.quit();
    }//end of main

}//end of class
