package tests;

import config.Setup;
import org.json.simple.JSONObject;
import org.json.simple.parser.ParseException;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.Utils;

import java.io.IOException;

public class LoginTest extends Setup {
    @Test (priority = 1, description = "verify user can not login with wrong creds")

    public void loginwithInvalidCreds(){
        LoginPage loginpage=new LoginPage(driver);
        loginpage.doLogin("admin@test.com","12345");
        String ActualValidationError=driver.findElement(By.tagName("p")).getText();
        Assert.assertTrue(ActualValidationError.contains("Invalid email or password"));
        cleardata();


    }
    @Test (priority = 2, description = "verify user can  login with valid creds",groups = "smoke")
    public void userLogin() throws IOException, ParseException {
        LoginPage loginpage=new LoginPage(driver);
        JSONObject userObject=Utils.readJsonData("src/test/resources/users.json");
//        String email="testuser@gmail.com";
//        String password="1234";
        loginpage.doLogin(userObject.get("email").toString(),userObject.get("password").toString());
        String ActualText=driver.findElement(By.tagName("h2")).getText();
        Assert.assertTrue(ActualText.contains("User Daily Costs"));
    }

    public void cleardata(){
        LoginPage loginPage=new LoginPage(driver);
        loginPage.txtemail.sendKeys(Keys.CONTROL+"a",Keys.BACK_SPACE);
        loginPage.txtpassword.sendKeys(Keys.CONTROL+"a",Keys.BACK_SPACE);

    }


}
