import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CalendarHandling
{

    public static void main(String[] args) throws InterruptedException {

       // System.setProperty("webdriver.chrome.driver","D:\\MyWorkspace\\SeleniumAutomation\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.spicejet.com/");
        driver.manage().window().maximize();

        Thread.sleep(2000);
        //driver.findElement(By.cssSelector(class, ".css-1dbjc4n r-1awozwy r-18u37iz r-1wtj0ep")
        //div[@class='r-1862ga2 r-1loqt21 r-1i10wst r-tceitz r-u8s1d css-76zvg2']
    }
}
