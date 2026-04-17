package BarclaysAssessment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.HashMap;

public class Demo
{

    public static void main(String[] args)
    {
        WebDriver driver = new ChromeDriver();


        //Task 1 - Get the WebPage title
        driver.get("https://projects.hackerearth.com/p7/index.html");
        driver.manage().window().maximize();
        String title = driver.getTitle();
        System.out.println("Title of the page= "+title);

        //Task 2- Get the main header
        WebElement header = driver.findElement(By.tagName("h1"));
        String headertext = header.getText();
        System.out.println("Page header ="+headertext);


        //Task 3 - Navigate to Articles and retrieve information
        WebElement art = driver.findElement(By.linkText("Articles"));
        art.click();
        String url1 = driver.getCurrentUrl();
        WebElement paragraph = (driver.findElement(By.xpath("//p[contains(text(),'Discover articles on various topics and enrich you')]")));
        String paragraph1 = paragraph.getText();
        WebElement head = driver.findElement(By.tagName("h1"));
        String h11 = head.getText();

        HashMap<String, String> map = new HashMap<>();
        map.put("url",url1);
        map.put("para",paragraph1);
        map.put("h1",h11);

        System.out.println("Url of Page="+map.get("url"));
        System.out.println("Paragraph of Page="+map.get("para"));
        System.out.println("Heading of Page="+map.get("h1"));

        //Task 4 - Navigate to the first article and retrieve information
        //Click on first article link
        WebElement Firstdiv = driver.findElement(By.xpath("//body//div[@id=\"root\"]//div//div//div[1]"));
        String first_div = Firstdiv.getText();
        System.out.println("First div text= "+first_div);

    }
}
