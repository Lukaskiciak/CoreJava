import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class XPaths {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver(); //open Chrome
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"); //go to page
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");

        //Enter password
        driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123");

        //Click on login
        driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();

        //Click on Leave button
        driver.findElement(By.xpath("//span[text()='Time']")).click();

        //Locate element with contains()
        driver.findElement(By.xpath("//button[contains(@type, 'submit')]")).click();

        //Locate element with starts-with()
        driver.findElement(By.xpath("//input[starts-with(@placeholder, 'Type')]")).sendKeys("John Mike Doe");

        //Locate the parent element
        driver.findElement(By.xpath("//button[@type='submit']/parent::div")).click();
    }
}
