import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RadioButtons {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        //Open radio button page
        driver.get("https://demoqa.com/radio-button");

        //Locate Yes radio button
        WebElement yesButton = driver.findElement(By.id("yesRadio"));

        //Click Yes radio button
        driver.findElement(By.xpath("//label[@for='yesRadio']")).click();

        //Verify whether selected
        System.out.println("Is Yes selected? " + yesButton.isSelected());
    }
}
