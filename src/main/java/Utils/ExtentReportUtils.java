package Utils;

import com.aventstack.extentreports.ExtentTest;

public class ExtentReportUtils {

    private static ExtentReportUtils instance = new ExtentReportUtils();

    public static ExtentReportUtils getInstance(){
        return instance;
    }

    ThreadLocal<ExtentTest> extent = new ThreadLocal<>();

    public ExtentTest getExtentTest(){
        return extent.get();
    }

    public void setExtentTest(ExtentTest test){
        extent.set(test);
    }

    public void removeExtentTest(){
        extent.remove();
    }

}
