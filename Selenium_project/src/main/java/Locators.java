import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class Locators {
    public static void main(String[] args) {
        WebDriver driver = new EdgeDriver(); //open Edge
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"); //go to page

        WebElement username = driver.findElement(By.name("username"));
        WebElement loginBtn = driver.findElement(By.className("orangehrm-login-slot"));
        WebElement company = driver.findElement(By.linkText("OrangeHRM, Inc"));
        int links = driver.findElements(By.tagName("a")).size();

        System.out.println(username);
        System.out.println(loginBtn);
        System.out.println(company);
        System.out.println(links);
    }
}
