import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class EnterUNAbsolutXPath {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver(); //open Edge
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"); //go to page
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        //Enter username
        driver.findElement(By.xpath("/html/body/div/div[1]/div/div[1]/div/div[2]/div[2]/form/div[1]/div/div[2]/input")).sendKeys("Admin");
        driver.findElement(By.xpath("/html/body/div/div[1]/div/div[1]/div/div[2]/div[2]/form/div[2]/div/div[2]/input")).sendKeys("admin123");
        driver.findElement(By.xpath("/html/body/div/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button")).click();
    }
}
