import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;

public class Datepicker {
    public static void main(String[] args) {

        System.setProperty("webdriver.chrome.driver", "E:\\Users\\pc\\PycharmProjects\\chromedriver-win64\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();

        driver.get("https://formy-project.herokuapp.com/datepicker");

        WebElement dateFiled = driver.findElement(By.id("datepicker"));
        dateFiled.sendKeys("09/01/2025");
        dateFiled.sendKeys(Keys.RETURN);

        driver.quit();
    }
}