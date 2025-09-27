package Utils;

public class Config {

    public static PropertiesUtils propertiesUtils = new PropertiesUtils();

    private static String ORANGEHRM_URL = propertiesUtils.prop.getProperty("url");

    private static String STR_URL = propertiesUtils.prop.getProperty("str_url");

    public String getOrangeHrmUrl(){
        return ORANGEHRM_URL;
    }

    public String getStrUrl(){
        return STR_URL;
    }
}
