package SpotifyListeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import GenericLibraries.BaseTest;
import GenericLibraries.WebDriverUtility;

/** TestNG listener: logs test lifecycle and captures a screenshot on failure. */
public class ListenerImplementation implements ITestListener {

    @Override
    public void onStart(ITestContext context) 
    {
        System.out.println("===== Suite/Test started: " + context.getName() + " =====");
    }

    @Override
    public void onTestStart(ITestResult result) 
    {
        System.out.println("[START]   " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) 
    {
        System.out.println("[PASSED]  " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestFailure(ITestResult result) 
    {
        String name = result.getMethod().getMethodName();
        System.out.println("[FAILED]  " + name + " -> " + result.getThrowable());
        if (BaseTest.driver != null)
        {
            String path = WebDriverUtility.takeScreenshot(BaseTest.driver, name);
            System.out.println("   Screenshot saved: " + "./seleniumSpotify/src/test/resources/screenshot");
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) 
    {
        System.out.println("[SKIPPED] " + result.getMethod().getMethodName());
    }

    @Override
    public void onFinish(ITestContext context)
    {
        System.out.println("===== Finished: " + context.getName() + " | passed=" + context.getPassedTests().size() + " failed=" + context.getFailedTests().size() + " skipped=" + context.getSkippedTests().size() + " =====");              
    }
}
