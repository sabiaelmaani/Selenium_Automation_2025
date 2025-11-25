package Day5_102025;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;

public class T1_DataDriven {
    public static void main(String[] args) throws InterruptedException {
        //initialize arrayList for sports
        ArrayList<String> sports = new ArrayList<>();
        sports.add("Soccer");
        sports.add("Basketball");
        sports.add("Baseball");
        sports.add("Cricket");
        sports.add("Football");

        //define the webdriver here Note: don't place this inside the for loop
        WebDriver driver = new ChromeDriver();

        //create a for loop to iterate through the entire sports array list
        for (int i = 0; i < sports.size(); i++) {
            //navigate to bing home page
            driver.navigate().to("https://www.bing.com");

            driver.manage().window().maximize();
            Thread.sleep(2000);

            //define the search field and results element into a WebElement
            WebElement searchBox = driver.findElement(org.openqa.selenium.By.xpath("//*[@name='q']"));
            WebElement searchResult = driver.findElement(org.openqa.selenium.By.xpath("//*[@id='b_tween_searchResults']"));

            //enter a keyword from the sports ArrayList on the search field
            searchBox.sendKeys(sports.get(i));

            //submit on the search field
            searchBox.submit();

            //wait for 2 seconds
            Thread.sleep(2000);

            //capture and store the search results
            String Result = searchResult.getText();

            //print out the results
            System.out.println("The search number for " + sports.get(i) + " is " + Result);

        }//end of loop

    }//end of main

}//end of class
