import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CheckBox
{

    public static void main(String[] args) {


       //System.setProperty("webdriver.chrome.driver", "D:\\MyWorkspace\\SeleniumAutomation\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.w3schools.com/tags/tryit.asp?filename=tryhtml5_input_type_checkbox");
        driver.manage().window().maximize();

        driver.findElement(By.id("vehicle1")).click();
    }

}
