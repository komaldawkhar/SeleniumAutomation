package TestNGDemo;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ExtentReportManager implements ITestListener
{
    public ExtentSparkReporter sparkReporter;
    public ExtentReports extent;
    public ExtentTest test;

    public void onStart(ITestContext context)
    {
        sparkReporter = new ExtentSparkReporter(System.getProperty("user.dir")+"/reports/myReport.html");

        sparkReporter.config().setDocumentTitle("Automation Report"); // Title of Report
        sparkReporter.config().setReportName("Functional Testing");
        sparkReporter.config().setTheme(Theme.DARK);

        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);

        extent.setSystemInfo("Computer name","localhost");
        extent.setSystemInfo("Environment","QA");
        extent.setSystemInfo("Tester Name","Kaustubh");
        extent.setSystemInfo("OS","Windows");
        extent.setSystemInfo("Browser name","Chrome");
    }

    public void onTestSuccess(ITestResult result)
    {
        test = extent.createTest(result.getName());//create a new entry in report
        test.log(Status.PASS,"Test case Passed is:"+result.getName()); //update status p/f/s

    }

    public void onTestFailure(ITestResult result)
    {
        test = extent.createTest(result.getName());
        test.log(Status.FAIL,"Test case Failed is:"+result.getName());
        test.log(Status.FAIL,"Test case Failed cause is: "+result.getThrowable());
    }

    public void onTestSkipped(ITestResult result)
    {
      test = extent.createTest(result.getName());
      test.log(Status.SKIP,"Test case skipped is: "+result.getName());
    }

    public void onFinish(ITestContext context)
    {
        extent.flush();
    }
}
