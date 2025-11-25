package Day9_110325;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import java.util.ArrayList;

public class T2_Dropdown_Xpath_Click {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        ArrayList<String> monthList = new ArrayList<>();
        monthList.add("Jan");
        monthList.add("Feb");
        monthList.add("Mar");
        monthList.add("Apr");
        monthList.add("May");
        monthList.add("Jun");
        monthList.add("Jul");
        monthList.add("Aug");
        monthList.add("Sep");

        /*
        This is a multi line block comment
        this is where you pass your summary
        here
        here
        here
         */

        for (int i = 0; i < monthList.size(); i++) {
            //navigate to mortgage calculator
            driver.navigate().to("https://www.mortgagecalculator.org");
            Thread.sleep(2500);

            //click on the month drop down
            driver.findElement(By.xpath("//*[contains(@name,'start_month')]")).click();
            //click on december using xpath text()
            driver.findElement(By.xpath("//*[text()='" + monthList.get(i) + "']")).click();

            Thread.sleep(2500);
        }//end of for loop
        driver.quit();

    } //end of main

} //end of class
