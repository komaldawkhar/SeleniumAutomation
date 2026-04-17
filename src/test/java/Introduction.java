import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Introduction
{
    public static void main(String[] args) {

        //System.setProperty("webdriver.chrome.driver","./chromedriver.exe");
        //Invoking browser
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://techieshub99.blogspot.com/");
        System.out.println("Page Title:-"+ driver.getTitle());
        System.out.println("Page Url:- "+driver.getCurrentUrl());
        driver.close();

    }
}
