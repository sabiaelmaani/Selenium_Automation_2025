package Day4_101425;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class T2_Get_Text {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();

        driver.navigate().to("https://www.bing.com/");
        driver.manage().window().maximize();
        driver.findElement(By.xpath("//*[@name='q']")).sendKeys("soccer");

        Thread.sleep(3000);

        driver.findElement(By.xpath("//*[@id='search_icon']")).click();

        Thread.sleep(3000);

        String result = driver.findElement(By.xpath("//*[@id='b_tween_searchResults']")).getText();

        System.out.println("the result is " + result);

        driver.quit();

    }//end of main
}//end of class
