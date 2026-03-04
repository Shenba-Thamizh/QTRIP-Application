package qtriptest.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;

public class LoginPage {

    WebDriver driver;
    String Loginurl="https://qtrip-qa-web.labs.crio.do/pages/login/";

    @FindBy(xpath="//input[@id='floatingInput']")
   WebElement emailInuptField;

   @FindBy(xpath="//input[@id='floatingPassword']")
   private WebElement passwordInuptField;

   @FindBy(xpath="//button[@type='submit']")
   private WebElement loginButton;
 

    public LoginPage(WebDriver driver){
        this.driver=driver;
        AjaxElementLocatorFactory AjaxElementLocatorFactory = new AjaxElementLocatorFactory(driver, 30);
        PageFactory.initElements(AjaxElementLocatorFactory, this);
    }

    public  HomePage performLogin(String email, String password) throws InterruptedException{
       
        emailInuptField.sendKeys(email);
        passwordInuptField.sendKeys(password);
        loginButton.click();
        
        
        HomePage homepage = new HomePage(driver);
         return homepage;
       
    }
    public void navigateToLoginPage(){
        if(!driver.getCurrentUrl().equals(Loginurl));
        driver.get(Loginurl);
    }

    public WebElement getLoginButton(){
        return loginButton;
    }
}