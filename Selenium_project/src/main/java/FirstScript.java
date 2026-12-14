import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FirstScript {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver(); //open Chrome
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"); //go to page
        System.out.println(driver.getTitle());
        System.out.println(driver.getCurrentUrl());
        driver.getPageSource();
        driver.manage().window().maximize();
        driver.getWindowHandle();
        driver.navigate().forward();
        driver.navigate().refresh();
        //driver.quit();
    }
}
