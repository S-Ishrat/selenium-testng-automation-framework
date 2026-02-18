package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.Utils;

import java.time.Duration;

public class DashboardPage {

    WebDriver driver;   // ✅ driver declared

    @FindBy(className= "add-cost-button")
    WebElement btnaddcost;

    @FindBy(id = "itemName")
    WebElement txtitemname;

    @FindBy(id = "amount")
    WebElement txtamount;

    @FindBy(id = "remarks")
    WebElement txtremarks;

    @FindBy(className = "submit-button")
    WebElement btnsubmit;

    // Constructor
    public DashboardPage(WebDriver driver){
      //  this.driver = driver;   // ✅ assign driver
        PageFactory.initElements(driver, this);
        this.driver=driver;
    }

    public void additems(String itemname, String amount) throws InterruptedException {


        btnaddcost.click();
        txtitemname.sendKeys(itemname);
        txtamount.sendKeys(amount);
        txtremarks.sendKeys("test");
        Utils.scrolldown(driver,500);
        btnsubmit.click();
        Thread.sleep(500);
        driver.switchTo().alert().accept();

    }
}
