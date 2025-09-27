package Utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.aventstack.extentreports.reporter.configuration.ViewName;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.util.concurrent.TimeUnit;

public class ExtentReportManager extends WebUIBaseClass implements ITestListener {
    Logger log = LogManager.getLogger(ExtentReportManager.class.getName());
    public ExtentSparkReporter sparkReporter;  // UI of report
    public ExtentReports extent;               // populate common info on the report
    public ExtentTest test;                    // Creating test case entries in report and update status of test methods

    long startTime,endTime,duration;

    public void onStart(ITestContext context){
        sparkReporter = new ExtentSparkReporter("target/Spark/MyAutomationReport.html");
        sparkReporter.config().setDocumentTitle("Automation Report");
        sparkReporter.config().setReportName("Functional Testing");
        sparkReporter.config().setTheme(Theme.DARK);

        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);
        extent.setSystemInfo("Operating System", System.getProperty("os.name"));
        extent.setSystemInfo("User Name", System.getProperty("user.name"));
        extent.setSystemInfo("Java Version",System.getProperty("java.version"));
        sparkReporter.viewConfigurer().viewOrder().as(new ViewName[] {ViewName.DASHBOARD, ViewName.TEST,ViewName.EXCEPTION,ViewName.CATEGORY}).apply();

    }

    public void onTestStart(ITestResult iTestResult){
        String testName = iTestResult.getMethod().getMethodName().toUpperCase();
        int paramsCount = iTestResult.getParameters().length;
        StringBuilder params = new StringBuilder();
        for(int i = 0; i<paramsCount; i++){
            String tempParam = iTestResult.getParameters()[i].toString();
            if(!tempParam.isEmpty()){
                params.append(tempParam);
                if(i < paramsCount - 1){
                    params.append(",");
                }
            }
        }
        if (paramsCount > 0){
            testName = testName + "(" + params + ")";
        }

        test = extent.createTest(testName, iTestResult.getMethod().getDescription().toUpperCase());
        ExtentReportUtils.getInstance().setExtentTest(test);
        log.info("Test {} started execution.",iTestResult.getMethod().getMethodName());

        String [] groups = iTestResult.getMethod().getGroups();
        TestCategory category = iTestResult.getMethod().getConstructorOrMethod().getMethod().getAnnotation(TestCategory.class);
        if (category != null){
            test.assignCategory(category.value());
        } else if (groups.length > 0) {
            for (String group : groups){
                test.assignCategory(group);
            }
        }else {
            test.assignCategory("Default");
        }
    }

    public void onTestSuccess(ITestResult iTestResult){
        ExtentReportUtils.getInstance().getExtentTest().pass(MarkupHelper.createLabel(
                iTestResult.getMethod().getMethodName().toUpperCase()+"Test case is PASSED", ExtentColor.GREEN));
        String imagePath = null;

        if (iTestResult.getMethod().getMethodName().contains("UI")){
            try {
                imagePath = getScreenShotBase64(driver);
            }catch (InterruptedException e){
                e.getStackTrace();
            }

            assert imagePath != null;
            ExtentReportUtils.getInstance().getExtentTest().log(Status.INFO, MediaEntityBuilder.createScreenCaptureFromBase64String(imagePath).build());
        }
//        if (iTestResult.getMethod().getMethodName().contains("APP")){
//            try{
//                imagePath = getScreenShotBase64(MobileAppBaseClass.driver);
//            }catch (InterruptedException e){
//                e.getStackTrace();
//            }
//            assert imagePath != null;
//            ExtentReportUtils.getInstance().getExtentTest().log(Status.INFO, MediaEntityBuilder.createScreenCaptureFromBase64String(imagePath).build());
//        }

        ExtentReportUtils.getInstance().removeExtentTest();
        log.info("Test {} passed.", iTestResult.getMethod().getMethodName());
    }

    public void onTestFailure(ITestResult iTestResult){
        if (ExtentReportUtils.getInstance().getExtentTest() != null && iTestResult != null){
            ExtentReportUtils.getInstance().getExtentTest().fail(MarkupHelper.createLabel(iTestResult.getName().toUpperCase()+"Test Case is FAILED",ExtentColor.RED));
            ExtentReportUtils.getInstance().getExtentTest().createNode("ERROR").fail(iTestResult.getThrowable());
        }else {
            log.error("iTestResult or ExtentReport instance is null....!!!!");
        }
        String imagePath = null;

        assert iTestResult !=null;
        if (iTestResult.getMethod().getMethodName().contains("UI")){
            try {
                imagePath = getScreenShotBase64(driver);
            }catch (InterruptedException e){
                e.getStackTrace();
            }

            assert imagePath != null;
            ExtentReportUtils.getInstance().getExtentTest().log(Status.INFO, MediaEntityBuilder.createScreenCaptureFromBase64String(imagePath).build());
        }

        ExtentReportUtils.getInstance().removeExtentTest();
        log.error("Test {} failed with error :- {}",iTestResult.getMethod().getMethodName(),iTestResult.getThrowable());
    }

    public void onTestSkipped(ITestResult iTestResult){
        ExtentReportUtils.getInstance().getExtentTest().skip(MarkupHelper.createLabel(iTestResult.getName().toUpperCase()+"Test case is SKIPPED",ExtentColor.ORANGE));
        ExtentReportUtils.getInstance().getExtentTest().createNode("SkipMessage").skip(iTestResult.getThrowable());
        ExtentReportUtils.getInstance().removeExtentTest();
        log.warn("Test {} Skipped. ", iTestResult.getMethod().getMethodName());
    }

    public void onFinish(ITestContext iTestContext){
        endTime = System.nanoTime();
        duration = (endTime - startTime) / 1000000;
        long minutes = TimeUnit.MILLISECONDS.toMinutes(duration);
        long seconds = TimeUnit.MICROSECONDS.toSeconds(duration) - TimeUnit.MINUTES.toSeconds(minutes);

        String executionTime = minutes + "minutes" + seconds +"seconds";
        extent.setSystemInfo("Execution Time", executionTime);
        extent.flush();
    }
}
