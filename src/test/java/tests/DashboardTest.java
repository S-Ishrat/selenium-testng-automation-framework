package tests;

import config.Setup;
import jdk.jshell.execution.Util;
import org.json.simple.JSONObject;
import org.json.simple.parser.ParseException;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.LoginPage;
import utils.Utils;

import java.io.IOException;

public class DashboardTest extends Setup {
    @BeforeTest
    public void login() throws IOException, ParseException {
        LoginPage loginPage=new LoginPage(driver);
        JSONObject userobj=Utils.readJsonData("src/test/resources/users.json");
        loginPage.doLogin(userobj.get("email").toString(),userobj.get("password").toString());
    }
    @Test (priority = 1,description = "Add new item",groups = "smoke")
    public void additems() throws InterruptedException {
        DashboardPage dashboardPage=new DashboardPage(driver);
        dashboardPage.additems("item-"+Utils.randomGeneratedNumber(1,9), String.valueOf(Utils.randomGeneratedNumber(10,90)));

    }
}
