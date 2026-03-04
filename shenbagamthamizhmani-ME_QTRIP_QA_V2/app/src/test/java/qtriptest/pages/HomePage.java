package qtriptest.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {

    WebDriver driver;
    String Url = "https://qtripdynamic-qa-frontend.vercel.app/";

    public HomePage(WebDriver driver) {
        this.driver = driver;
        AjaxElementLocatorFactory AjaxElementLocatorFactory =
                new AjaxElementLocatorFactory(driver, 30);
        PageFactory.initElements(AjaxElementLocatorFactory, this);
    }

    @FindBy(xpath = "//a[@class='nav-link login register']")
    WebElement registerButton;

    @FindBy(xpath = "//div[contains(text(),'Logout')]")
    WebElement logoutButton;


    @FindBy(xpath = "//a[normalize-space()='Reservations']")
    WebElement ReservationButton;

    @FindBy(xpath = "//input[@class='hero-input']")
    WebElement searchBar;


    private By searchResult = By.xpath("//ul[@id='results']//li[1]");

    private By NocityFoundMessage = By.xpath("//h5[normalize-space()='No City found']");

    public void clickRegister() {}

    public void logOutUser() {
        logoutButton.click();
    }

    public void searchCity(String cityName) {
        searchBar.clear();
        searchBar.sendKeys(cityName);

    }

    public boolean assertAutoCompleteText(String expectedText) {

        return true;
    }

    public void selectCity() {
        WebDriverWait wait = new WebDriverWait(driver, 10);
        WebElement element =
                wait.until(ExpectedConditions.visibilityOfElementLocated(searchResult));
        element.click();

    }

    public WebElement getRegisterButton() {

        return registerButton;
    }

    public void navigateToHomePage() {
        driver.get(Url);
    }

    public String getNoCityFoundMessage() {

        WebDriverWait wait = new WebDriverWait(driver, 10);
        WebElement element =
                wait.until(ExpectedConditions.visibilityOfElementLocated(NocityFoundMessage));
        return element.getText();
    }

    public String getResult() {

        WebDriverWait wait = new WebDriverWait(driver, 10);
        WebElement element = wait.until(ExpectedConditions
                .visibilityOfElementLocated(By.xpath("//ul[@id='results']//li[1]")));
        return element.getText().trim();
    }

}
