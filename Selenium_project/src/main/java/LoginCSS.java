import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import java.time.Duration;

public class LoginCSS {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver(); //open Edge
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"); //go to page
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));


        //Enter username
        driver.findElement(By.cssSelector("input[name='username']")).sendKeys("Admin");

        //Enter password
        driver.findElement(By.cssSelector("input[name='password']")).sendKeys("admin123");

        //Click the login button
        driver.findElement(By.cssSelector("button[type='submit']")).click();
    }
}
