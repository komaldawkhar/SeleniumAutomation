import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.io.IOException;


public class ScreenshotDemo
{

    public static void main(String[] args) throws IOException {
        //Set the path of chromedriver exe file
        //System.setProperty("webdriver.chrome.driver","D:\\MyWorkspace\\SeleniumAutomation\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.google.com");
        driver.manage().window().maximize();

        //Capture the screenshot
        TakesScreenshot screenshot = (TakesScreenshot) driver;
        File srcfile = screenshot.getScreenshotAs(OutputType.FILE);

        //Specify destination file path
        String filePath = "D:\\MyWorkspace\\SeleniumAutomation\\Screenshots\\screenshot1.png";
        File destFile = new File(filePath);

        //Copy the captured screenshot to the destination
        FileHandler.copy(srcfile, destFile);


    }
}
