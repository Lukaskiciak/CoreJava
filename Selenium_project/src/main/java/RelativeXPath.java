import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class RelativeXPath {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver(); //open Edge
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"); //go to page
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");

        //Enter password
        driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123");

        //Click on login
        driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();

        //Click on PIM butt
        driver.findElement(By.xpath("//span[text()='PIM']")).click();

        //Start typing the employee name
        driver.findElement(By.xpath("input[@placeholder='Type for hint...']")).sendKeys("Ash J Tyson");

        //Click the search button
        driver.findElement(By.xpath("//button[normalize-space()='Search']")).click();

        //Locate Reset button
        driver.findElement(By.xpath("//button[contains(@type, 'reset')]")).click();
    }
}
