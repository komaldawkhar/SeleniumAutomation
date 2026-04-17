import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleTabWindow
{

    public static void main(String[] args) {

        //System.setProperty("webdriver.chrome.driver","D:\\MyWorkspace\\SeleniumAutomation\\chromedriver.exe");
        //WebDriverManager
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.amazon.co.in");
        driver.manage().window().maximize();

         //Selenium 3
        //driver.findElement(By.cssSelector("body")).sendKeys(Keys.CONTROL+"t");
        //driver.switchTo().newWindow(WindowType.WINDOW);
        driver.switchTo().newWindow(WindowType.TAB);
        driver.get("https://www.flipkart.com/");



    }
}
