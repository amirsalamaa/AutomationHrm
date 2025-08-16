package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    WebDriver driver;

    //locators
    private By userNameField = By.name("email");
    private By passwordField = By.name("password");
    private By LoginButton = By.xpath("//button[normalize-space()='Login']");
    private By nameField = By.name("name");
    private By emailField = By.xpath("//input[@data-qa='signup-email']");
    private By signupButton = By.xpath("//button[normalize-space()='Signup']");

    //constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    //actions
    public void enterUserName(String username) {
        driver.findElement(userNameField).sendKeys(username);
    }

    public void enterPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }

    public void submitLogin() {
        driver.findElement(LoginButton).click();
    }

    public void Login(String username, String password) {
        enterUserName(username);
        enterPassword(password);
        submitLogin();
    }

    public void enterName(String name) {
        driver.findElement(nameField).sendKeys(name);
    }

    public void enterEmail(String email) {
        driver.findElement(emailField).sendKeys(email);
    }

    public void submitRegister() {
        driver.findElement(signupButton).click();
    }

    public void signUp(String name, String email) {
        enterName(name);
        enterEmail(email);
        submitRegister();
    }

}
