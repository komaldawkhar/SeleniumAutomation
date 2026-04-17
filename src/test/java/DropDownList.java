import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDownList {

    public static void main(String[] args) {

      //System.setProperty("webdriver.chrome.driver","D:\\MyWorkspace\\SeleniumAutomation\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.bstackdemo.com/");
        driver.manage().window().maximize();

        WebElement dropdown = driver.findElement(By.xpath("//div[@class='sort']//select"));
        Select sel = new Select(dropdown);
        //sel.selectByIndex(2);
        //sel.selectByValue("lowestprice");
        sel.selectByVisibleText("Highest to lowest");

    }
}
