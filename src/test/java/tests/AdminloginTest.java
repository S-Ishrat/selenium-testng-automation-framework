package tests;

import config.Setup;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import pages.LoginPage;

import java.time.Duration;

public class AdminloginTest extends Setup {
    @Test(description = "admin can login", groups = "smoke")
    public void adminlogin(){
        LoginPage loginPage=new LoginPage(driver);
        //loginPage.doLogin("admin@test.com","admin123");
        loginPage.doLogin(System.getProperty("email"),System.getProperty("password"));

        WebDriverWait wait=new WebDriverWait(driver, Duration.ofDays(30));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("total-count")));
        System.out.println(driver.findElement(By.className("total-count")));


    }
}
