package Utils;

import UIPages_Locators.LoginPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.util.NumberToTextConverter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Iterator;

public class WebUIBaseClass {
    private static Logger log;
    public static WebDriver driver;
    public static WebDriverWait wait;
    public static Config config = new Config();
    public static String TestDataSheet = System.getProperty("user.dir")+"\\src\\main\\resources\\TestData\\UITestData.xlsx";

    public static LoginPage lp;

    public WebUIBaseClass(){
        log = LogManager.getLogger((WebUIBaseClass.class.getName()));
    }

    public static void initializeBrowser(String url){
        log.info("Driver initialization");
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().window().maximize();;
        driver.get(url);
        log.info("Launching URL:-{} for chrome", url);
    }

    public void initialize(){
        String url = config.getOrangeHrmUrl();
        initializeBrowser(url);

    }

    public static String getScreenShotBase64(WebDriver tdriver) throws InterruptedException{
        Thread.sleep(5000);
        TakesScreenshot newScreen  = (TakesScreenshot) tdriver;
        String scnShot = newScreen.getScreenshotAs(OutputType.BASE64);
        return "data:image/jpg;base64, " + scnShot;
    }

    public static ArrayList<String> getData(String filePath, String testCaseName, String sheetName) throws IOException {
        ArrayList<String> TestData = new ArrayList<>();
        FileInputStream fis = new FileInputStream(filePath);
        XSSFWorkbook workbook = new XSSFWorkbook(fis);
        DataFormatter formatter = new DataFormatter();
        int sheets = workbook.getNumberOfSheets();

        for (int i = 0; i<sheets; i++){
            if (workbook.getSheetName(i).contentEquals(sheetName)){
                XSSFSheet sheet =workbook.getSheetAt(i);
                for(Row firstRow:sheet){
                    Iterator<Cell> cells = firstRow.cellIterator();
                    while(cells.hasNext()){
                       Cell value =  cells.next();
                       String cellValue = formatter.formatCellValue(value);
                       if (cellValue.equalsIgnoreCase(testCaseName)){
                           while(cells.hasNext()){
                               Cell c = cells.next();
                               if (c.getCellType() == CellType.STRING){
                                   TestData.add(c.getStringCellValue());
                               } else if (c.getCellType() == CellType.BOOLEAN) {
                                   TestData.add(String.valueOf(c.getBooleanCellValue()));
                               } else if (c.getCellType() == CellType.BLANK) {
                                   TestData.add("Null");
                               }else {
                                   if(DateUtil.isCellDateFormatted(c)){
                                       SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
                                       TestData.add(dateFormat.format(c.getDateCellValue()));
                                   }else {
                                       TestData.add(NumberToTextConverter.toText(c.getNumericCellValue()));
                                   }
                               }
                           }
                       }
                    }
                }
            }
        }workbook.close();
        return TestData;
    }


}
