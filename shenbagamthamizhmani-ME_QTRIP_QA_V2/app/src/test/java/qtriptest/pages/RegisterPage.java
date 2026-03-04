package qtriptest.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;
import org.testng.Assert;

public class RegisterPage {

    
    public WebDriver driver;
    private String email;
    private String password; 
    private String loginURL= "https://qtrip-qa-web.labs.crio.do/pages/login/";

   @FindBy(xpath="(//input[@id='floatingInput'])[1]")
   WebElement emailInuptField;

   @FindBy(xpath="(//input[@id='floatingPassword'])[1]")
   private WebElement passwordInuptField;

   @FindBy(xpath="(//input[@id='floatingPassword'])[2]")
   private WebElement confirmPasswordInuptField;

    @FindBy(xpath="(//button[normalize-space()='Register Now'])[1]")
    private WebElement registerButton;

    public RegisterPage(WebDriver driver){
        this.driver=driver;
        AjaxElementLocatorFactory AjaxElementLocatorFactory = new AjaxElementLocatorFactory(driver, 30);
        PageFactory.initElements(AjaxElementLocatorFactory, this);
    }

    public void registerNewUser( String email,String password,String confirmPassword) throws InterruptedException{
        driver.get("https://qtrip-qa-web.labs.crio.do/pages/register/");
        this.email=email;
        this.password=password;
        Thread.sleep(3000);
        emailInuptField.sendKeys(email);
        passwordInuptField.sendKeys(password);
        confirmPasswordInuptField.sendKeys(confirmPassword);
        registerButton.click();
        Thread.sleep(10000);
        
        LoginPage loginpage = new LoginPage(driver);
        
        Assert.assertEquals(loginpage.getLoginButton().getText(),"Login to QTrip");
    }


    public String getEmail(){
       if(this.email.equals(null)){
        return "please register a user first";
       }
        return this.email;
    }

    public String getPassword(){
        
        if(this.password.equals(null)){
            return "please register a user first";
           }
        return this.password;

    }

}
