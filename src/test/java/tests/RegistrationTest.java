package tests;

import com.github.javafaker.Faker;
import config.Setup;
import config.UserModel;
import org.json.simple.parser.ParseException;
import org.openqa.selenium.By;
import org.testng.annotations.Test;
import pages.RegPage;
import utils.Utils;

import java.io.IOException;

public class RegistrationTest extends Setup {
    @Test (priority = 1,description = "user can register with mantadory field only",groups = "smoke")
    public void userRegistration() throws ParseException, IOException, InterruptedException {
        RegPage regpage = new RegPage(driver);
        Faker faker = new Faker();
        String firstname = faker.name().firstName();
        String lastname="";
        String email = "sample+" + firstname + "@gmail.com";
        String password = "1234";
        String phonenumber = "0189" + Utils.randomGeneratedNumber(1000000, 9999999);
        String address="";
        driver.findElement(By.partialLinkText("Register")).click();

        UserModel usermodel=new UserModel(); //creating an empty model object
        usermodel.setFirstname(firstname);
        usermodel.setEmail(email);
        usermodel.setPassword(password);
        usermodel.setPhonenumber(phonenumber);

        regpage.doRegistraion(usermodel);
        Utils.saveData(usermodel);
    }

@Test (priority = 2)
    public void FullRegistration() throws ParseException, IOException, InterruptedException {
        RegPage regpage = new RegPage(driver);
        Faker faker = new Faker();
        String firstname = faker.name().firstName();
        String lastname=faker.name().lastName();
        String email = "sample+" + firstname + "@gmail.com";
        String password = "1234";
        String phonenumber = "0189" + Utils.randomGeneratedNumber(1000000, 9999999);
        String address="dhaka";
        driver.findElement(By.partialLinkText("Register")).click();

        UserModel usermodel=new UserModel();
        usermodel.setFirstname(firstname);
        usermodel.setLastname(lastname);
        usermodel.setEmail(email);
        usermodel.setPassword(password);
        usermodel.setPhonenumber(phonenumber);
        usermodel.setAddress(address);

        regpage.doRegistraion(usermodel);
        Utils.saveData(usermodel);
    }
}
