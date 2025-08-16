package tests;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.RegisterPage;

import java.time.Duration;


public class RegisterTest extends BaseTests {

    @Test
    public void Register() throws InterruptedException {
        String expectedUrl = "https://www.automationexercise.com/account_created";
        LoginPage loginPage = new LoginPage(driver);
        RegisterPage registerPage = new RegisterPage(driver);
        loginPage.signUp("Name", "userr55Emaill@gmail.com");
        Thread.sleep(300);
        registerPage.maleSelction();
        registerPage.fillPersonalData(
                "your passoword",
                "1",
                "March",
                "2020",
                "fname",
                "lname",
                "companyName",
                "addressOne",
                "addressTwo",
                "India",
                "city",
                "state",
                "11111",
                "0100000");


        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.urlToBe(expectedUrl));
        // Get the actual current URL
        String actualUrl = driver.getCurrentUrl();

        //Assert that the actual URL matches the expected URL
        Assert.assertEquals(actualUrl, expectedUrl, "redirection is failed");
    }


}
