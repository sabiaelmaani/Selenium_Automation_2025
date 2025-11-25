package Day6_102125;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class T1_get_Title {
    public static void main(String[] args) {

        //define the webdriver here
        WebDriver driver = new ChromeDriver();

        //navigate to google home page
        driver.navigate().to("https://www.google.com");

        //maximize the driver
        driver.manage().window().maximize();

        //get the title of the page and store it into a string variable
        String title = driver.getTitle();

        //verify the actual title with the expected title
        if(title.equals("Google")){
            System.out.println("Title matches. Test Passed");
        } else {
            System.out.println("Title doesn't match. Test Failed");
        }//end of if else

    }//end of main

}//end of class

