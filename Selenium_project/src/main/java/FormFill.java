import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class FormFill {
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

        //Click on PIM module
        driver.findElement(By.xpath("//span[text()='PIM']")).click();

        //Click on Add Employee button
        driver.findElement(By.xpath("//a[text()='Add Employee']")).click();

        //Enter name
        driver.findElement(By.xpath("//input[@placeholder='First Name']")).sendKeys("John");

        //Enter surname
        driver.findElement(By.xpath("//input[@placeholder='Last Name']")).sendKeys("Smith");

        //Click on save
        driver.findElement(By.xpath("//button[normalize-space()='Save']")).click();

        //Check toast message
        WebElement toast = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".oxd-toast-content-text")));

        String message = toast.getText();
        System.out.println("Toast message: " + message);

    }
}
