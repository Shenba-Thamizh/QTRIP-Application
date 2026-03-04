package qtriptest.tests;

import qtriptest.DP;
import qtriptest.pages.HomePage;
import qtriptest.pages.LoginPage;
import java.net.MalformedURLException;
import java.net.URL;
import static qtriptest.driverManager.driverSingleton.*;
import org.openqa.selenium.remote.BrowserType;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class testCase_01 {
    static RemoteWebDriver driver;

    @BeforeTest(alwaysRun = true)
    public void BeforeTest() throws MalformedURLException {
        driver = getDriver();
        getURL(url);
        

        DesiredCapabilities capabilities = new DesiredCapabilities();
        capabilities.setBrowserName(BrowserType.CHROME);

        driver = new RemoteWebDriver(
                new URL("http://localhost:8082/wd/hub"),
                capabilities
                
        );
    }

    public static void logStatus(String type, String message, String status) {
        System.out.println(String.format(
                "%s | %s | %s | %s",
                java.time.LocalDateTime.now(),
                type,
                message,
                status
        ));
    }

    @Test(
        dataProvider = "test-data",
        dataProviderClass = DP.class,
        enabled = true,
        priority = 1,
        description = "login and logout test case"
    )
    public void TestCase01(String username, String password) throws InterruptedException {

        logStatus("Login user", "login Method", "Started");

        LoginPage loginpage = new LoginPage(driver);
        loginpage.navigateToLoginPage();

        HomePage homepage1 = loginpage.performLogin(username, password);
        Thread.sleep(10000);

        Assert.assertEquals(
                driver.getCurrentUrl(),
                "https://qtrip-qa-web.labs.crio.do/"
        );

        logStatus("Login user", "login Method", "Finished");

        logStatus("Logout user", "logout Method", "Started");

        Assert.assertEquals(
                driver.getCurrentUrl(),
                "https://qtrip-qa-web.labs.crio.do/"
        );

        logStatus("Logout user", "logout Method", "Finished");
    }
}