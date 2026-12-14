import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class JavaScriptAlerts {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver(); //open Chrome
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"); //go to page
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();
        Alert alert = driver.switchTo().alert();

        System.out.println("Alert message: " + alert.getText());

        alert.accept();
        System.out.println("Alert accepted");

        driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();

        System.out.println("Alert message: " + alert.getText());

        alert.accept();
        System.out.println("Alert accepted");

        driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();

        System.out.println("Alert message: " + alert.getText());

        alert.accept();
        System.out.println("Alert accepted");
    }

    }
