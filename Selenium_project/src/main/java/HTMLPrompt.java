import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HTMLPrompt {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver(); //open Chrome
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"); //go to page
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");

        //Enter password
        driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123");

        //Click on login
        driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();

        //Click PIM
        driver.findElement(By.xpath("//span[text()='PIM']")).click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        //Select an employee
        driver.findElement(By.xpath("/html/body/div/div[1]/div[2]/div[2]/div/div[2]/div[3]/div/div[2]/div[1]/div/div[5]")).click();

        //Click Delete button
        driver.findElement(By.xpath("//button[contains(@class, 'oxd-button--label-danger')]")).click();

        //Handle HTML popup - Click No, Cancel
        driver.findElement(By.xpath("//button[normalize-space()='No, Cancel']")).click();

        System.out.println("HTML popup handled successfully");
    }
}
