import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertDemo
{


    public static void main(String[] args) {

        //System.setProperty("webdriver.chrome.driver","D:\\MyWorkspace\\SeleniumAutomation\\chromedriver.exe");

       // WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        driver.manage().window().maximize();

        driver.findElement(By.id("name")).sendKeys("Komal");
        driver.findElement(By.cssSelector("[id='alertbtn']")).click();

        driver.switchTo().alert().accept();

    }
}
