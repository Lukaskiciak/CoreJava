import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class NativeDropdown {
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

        //Click on my info
        driver.findElement(By.xpath("//span[text()='My Info")).click();

        //Locate nationality dropdown
        WebElement nationality = driver.findElement(By.xpath(".oxd-icon bi-caret-down-fill oxd-select-text--arrow"));
    }
}