import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class FirstLogin {
    public static void main(String[] args) {
        WebDriver driver = new EdgeDriver(); //open Edge
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"); //go to page

        //Get title in Chrome
        System.out.println(driver.getTitle());
        driver.quit();
    }
}
