package pages;

import config.UserModel;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class RegPage {
    @FindBy(id="firstName")
    WebElement txtFirstName;
   // WebElement txtLastName;

    @FindBy(id="lastName")
    WebElement txtLastName;
    @FindBy(id="email")
    WebElement txtEmail;
    @FindBy(id="password")
    WebElement txtPassword;
    @FindBy(id="phoneNumber")
    WebElement txtPhoneNumber;
    @FindBy(id="address")
    WebElement txtAddress;
    @FindBy(css="[type=radio]")
    List<WebElement> rbgender;
    @FindBy(css="[type=checkbox]")
    WebElement checkbox;
    @FindBy(id="register")
    WebElement btnSubmit;

    public RegPage(WebDriver driver){
        PageFactory.initElements(driver,this);
    }

    public void doRegistraion(UserModel usermodel) throws InterruptedException {
        txtFirstName.sendKeys(usermodel.getFirstname());
        txtLastName.sendKeys(usermodel.getLastname()==null?"":usermodel.getLastname());
        txtEmail.sendKeys(usermodel.getEmail());
        txtPassword.sendKeys(usermodel.getPassword());
        txtPhoneNumber.sendKeys(usermodel.getPhonenumber());
        txtAddress.sendKeys(usermodel.getAddress()==null?"":usermodel.getAddress());
        rbgender.get(0).click();
        checkbox.click();
        btnSubmit.click();
        Thread.sleep(5000);


    }

//    public void doRegistraion(String firstname,String email,String password,String phonenumber){
//        txtFirstName.sendKeys(firstname);
//        //txtLastName.sendKeys(lastname);
//        txtEmail.sendKeys(email);
//        txtPassword.sendKeys(password);
//        txtPhoneNumber.sendKeys(phonenumber);
//        //txtAddress.sendKeys(address);
//        rbgender.get(0).click();
//        checkbox.click();
//        btnSubmit.click();
//
//
//    }






}
