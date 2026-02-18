package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
    @FindBy(id="email")
    public WebElement txtemail;
    @FindBy(id="password")
    public WebElement txtpassword;
    @FindBy(css="[type=submit]")
    WebElement btnlogin;

    public LoginPage(WebDriver driver){
        PageFactory.initElements(driver,this);
    }

    public void doLogin(String email,String password){
        txtemail.sendKeys(email);
        txtpassword.sendKeys(password);
        btnlogin.click();
    }
}
