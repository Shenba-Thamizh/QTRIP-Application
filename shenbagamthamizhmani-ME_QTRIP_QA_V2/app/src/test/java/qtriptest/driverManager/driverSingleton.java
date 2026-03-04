package qtriptest.driverManager;

import java.net.MalformedURLException;
import java.net.URL;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

public class driverSingleton {

    //1. Create remote WD obj and initiate to null
    private static RemoteWebDriver driver = null;

    //2. Create constructor
    private driverSingleton(){}

    //3. Create public static get method and create instance of driver if it is null
    public static RemoteWebDriver getDriver() throws MalformedURLException{
        if(driver == null){
            ChromeOptions options = new ChromeOptions();
            driver = new RemoteWebDriver(new URL("http://localhost:8082/wd/hub"),options);
        }
        return driver;
    }
    public static void getURL(String URL) throws InterruptedException{
        driver.manage().window().maximize();
        driver.get(URL);//Navigate to URL
        Thread.sleep(2000);
    }


    
    
    
}


