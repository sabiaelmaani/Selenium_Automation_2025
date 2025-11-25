package Day10_110425;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class T1_Try_Catch {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        //navigate to mlcalc home page
        driver.navigate().to("https://www.mlcalc.com");
        Thread.sleep(2500);

        //clear and enter new value on purchase price using try catch
        try {
            WebElement pPrice = driver.findElement(By.xpath("//*[@name='ma']"));
            pPrice.clear();
            pPrice.sendKeys("450000");
        } catch (Exception e) {
            System.out.println("Unable to enter value on Purchase Price " + e);
        }//end of try catch

        //clear and enter new value on down payment using try catch
        try {
            WebElement dPayment = driver.findElement(By.xpath("//*[@name='dp']"));
            dPayment.clear();
            dPayment.sendKeys("60000");
        } catch (Exception e) {
            System.out.println("Unable to enter value on Down Payment " + e);

        }//end of try catch
        //clear and enter a new value on interest rate using try catch
        try {
            WebElement intRate = driver.findElement(By.xpath("//*[@name='ir']"));
            intRate.clear();
            intRate.sendKeys("3");
        } catch (Exception e) {
            System.out.println("Unable to enter value on Interest Rate " + e);
        }//end of try catch

        //click on calculate button using try catch
        try {
            WebElement calcButton = driver.findElement(By.xpath("//*[@value='Calculate']"));
            calcButton.click();
        } catch (Exception e) {
            System.out.println("Unable to click on Calculate button " + e);
        }//end of try catch

        //capture the monthly payment amount using try catch
        try {
            String mPayment = driver.findElements(By.xpath("//*[@style='font-size: 32px']")).get(0).getText();
            System.out.println("The monthly payment is: " + mPayment);
        } catch (Exception e) {
            System.out.println("Unable to capture monthly payment amount " + e);
        }//end of try catch

    }//end of main
}//end of class
