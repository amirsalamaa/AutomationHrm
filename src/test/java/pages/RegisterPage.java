package pages;


import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class RegisterPage {
    WebDriver driver;


    // Locators
    private By male = By.id("uniform-id_gender1");
    private By female = By.id("uniform-id_gender2");
    private By password = By.id("password");
    private By dayDropDown = By.id("days");
    private By monthDropDown = By.id("months");
    private By yearDropDown = By.id("years");
    private By newsLetter = By.id("newsletter");
    private By specialOffers = By.id("optin");
    private By firstNameField = By.id("first_name");
    private By lastNameField = By.id("last_name");
    private By company = By.id("company");
    private By firstAddress = By.id("address1");
    private By secondAddress = By.id("address2");
    private By countryDropDown = By.id("country");
    private By stateField = By.id("state");
    private By cityField = By.id("city");
    private By zipCodeField = By.id("zipcode");
    private By mobileNumberField = By.id("mobile_number");
    private By createAccBtn = By.xpath("//button[normalize-space()='Create Account']");

    // Constructor
    public RegisterPage(WebDriver driver) {
        this.driver = driver;
    }

    // Scroll helper
    private void scrollUntilVisible(By locator, int maxAttempts, int waitMillis) {
        Actions actions = new Actions(driver);
        int attempts = 0;

        while (attempts < maxAttempts) {
            try {
                WebElement element = driver.findElement(locator);
                if (element.isDisplayed()) {
                    actions.moveToElement(element).perform();
                    break;
                } else {
                    ((JavascriptExecutor) driver).executeScript(
                            "arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", element);
                    Thread.sleep(waitMillis);
                    attempts++;
                }
            } catch (NoSuchElementException | InterruptedException e) {
                attempts++;
            }
        }
    }

    // action methods
    public void maleSelction() {
        driver.findElement(male).click();
    }

    public void femaleSelection() {
        driver.findElement(female).click();
    }

    public void fillPassword(String pass) {
        scrollUntilVisible(password, 30, 200);
        driver.findElement(password).sendKeys(pass);
    }

    public void fillBirthday(String day, String month, String year) {
        scrollUntilVisible(dayDropDown, 5, 200);
        new Select(driver.findElement(dayDropDown)).selectByVisibleText(day);
        new Select(driver.findElement(monthDropDown)).selectByVisibleText(month);
        new Select(driver.findElement(yearDropDown)).selectByVisibleText(year);

    }

    public void submitLettersAndOffers() {
        scrollUntilVisible(specialOffers, 5, 200);
        driver.findElement(specialOffers).click();
        driver.findElement(newsLetter).click();
    }

    public void fillFirstName(String firstName) {
        scrollUntilVisible(firstNameField, 5, 200);
        driver.findElement(firstNameField).sendKeys(firstName);
    }

    public void fillLastName(String lastName) {
        scrollUntilVisible(lastNameField, 5, 200);
        driver.findElement(lastNameField).sendKeys(lastName);
    }

    public void fillCompanyname(String companyName) {
        scrollUntilVisible(company, 5, 200);
        driver.findElement(company).sendKeys(companyName);
    }

    public void fillAddresses(String addressOne, String addressTwo) {
        scrollUntilVisible(secondAddress, 5, 200);
        driver.findElement(firstAddress).sendKeys(addressOne);
        driver.findElement(secondAddress).sendKeys(addressTwo);
    }

    public void chooseCountry(String Country) {
        scrollUntilVisible(countryDropDown, 5, 200);
        new Select(driver.findElement(countryDropDown)).selectByVisibleText(Country);
    }

    public void fillState(String state) {
        scrollUntilVisible(stateField, 5, 200);
        driver.findElement(stateField).sendKeys(state);

    }

    public void fillCity(String city) {
        scrollUntilVisible(cityField, 5, 200);
        driver.findElement(cityField).sendKeys(city);

    }

    public void fillZipCode(String zipcode) {
        scrollUntilVisible(zipCodeField, 5, 200);
        driver.findElement(zipCodeField).sendKeys(zipcode);

    }

    public void fillMobileNumber(String mobileNumber) {
        scrollUntilVisible(mobileNumberField, 5, 200);
        driver.findElement(zipCodeField).sendKeys(mobileNumber);

    }


    public void submitCreateAccount() {
        scrollUntilVisible(createAccBtn, 5, 200);
        driver.findElement(createAccBtn).submit();
    }

    public void fillPersonalData(
            String password,
            String day,
            String month,
            String year,
            String fname,
            String lname,
            String companyName,
            String addressOne,
            String addressTwo,
            String country,
            String city,
            String state,
            String zipCode,
            String mobileNumber) {
        fillPassword(password);
        fillBirthday(day, month, year);
        submitLettersAndOffers();
        fillFirstName(fname);
        fillLastName(lname);
        fillCompanyname(companyName);
        fillAddresses(addressOne, addressTwo);
        fillCity(city);
        chooseCountry(country);
        fillState(state);
        fillZipCode(zipCode);
        fillMobileNumber(mobileNumber);
        submitCreateAccount();

    }
}
