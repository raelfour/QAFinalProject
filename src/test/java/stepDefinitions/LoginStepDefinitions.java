package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.datatable.DataTable;
import pages.LoginPage;
import pages.HomePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

public class LoginStepDefinitions {
    private WebDriver driver;
    private LoginPage loginPage;
    private HomePage homePage;

    @Before
    public void setUp() {
        String browserName = System.getProperty("browser", "chrome").toLowerCase();
        boolean headless = Boolean.parseBoolean(System.getProperty("headless", "true"));

        switch (browserName) {
            case "chrome":
                WebDriverManager.chromedriver().setup();
                ChromeOptions chromeOptions = new ChromeOptions();
                if (headless) chromeOptions.addArguments("--headless");
                chromeOptions.addArguments("--no-sandbox", "--disable-dev-shm-usage");
                driver = new ChromeDriver(chromeOptions);
                break;
            case "firefox":
            default:
                WebDriverManager.firefoxdriver().setup();
                FirefoxOptions firefoxOptions = new FirefoxOptions();
                if (headless) firefoxOptions.addArguments("--headless");
                driver = new FirefoxDriver(firefoxOptions);
                break;
        }

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        driver.manage().window().maximize();

        loginPage = new LoginPage(driver);
        homePage = new HomePage(driver);
    }

    @After
    public void tearDown() {
        if (driver != null) {
            try {
                driver.switchTo().alert().dismiss();
            } catch (Exception e) {
                // No alert present
            }
            driver.quit();
        }
    }

    @Given("I am on the demoblaze homepage")
    public void i_am_on_the_demoblaze_homepage() {
        homePage.navigateToHome();
    }

    @When("I click on the login link")
    public void i_click_on_the_login_link() {
        loginPage.clickLoginLink();
    }

    @When("I enter username {string}")
    public void i_enter_username(String username) {
        loginPage.enterUsername(username);
    }

    @When("I enter password {string}")
    public void i_enter_password(String password) {
        loginPage.enterPassword(password);
    }

    @When("I click on the login button")
    public void i_click_on_the_login_button() {
        loginPage.clickLoginButton();
    }

    @Then("I should be logged in successfully")
    public void i_should_be_logged_in_successfully() {
        assertThat(loginPage.isLoggedIn())
                .as("User should be logged in successfully")
                .isTrue();
    }

    @Then("I should see {string} message")
    public void i_should_see_welcome_message(String expectedMessage) {
        String welcomeMessage = loginPage.getWelcomeMessage();
        assertThat(welcomeMessage)
                .as("Welcome message should contain expected text")
                .contains(expectedMessage.replace("Welcome ", ""));
    }

    @Then("I should see product categories")
    public void i_should_see_product_categories() {
        assertThat(homePage.areProductCategoriesVisible())
                .as("Product categories should be visible")
                .isTrue();
    }

    @Then("I should see products displayed")
    public void i_should_see_products_displayed() {
        assertThat(homePage.areProductsDisplayed())
                .as("Products should be displayed")
                .isTrue();
    }

    @When("I click on {string} category")
    public void i_click_on_category(String categoryName) {
        homePage.clickCategory(categoryName);
    }

    @Then("I should see {string} products displayed")
    public void i_should_see_category_products_displayed(String categoryType) {
        assertThat(homePage.areProductsDisplayed())
                .as(categoryType + " products should be displayed")
                .isTrue();
    }

    @When("I click on the first product")
    public void i_click_on_the_first_product() {
        homePage.clickFirstProduct();
    }

    @When("I click on {string} button")
    public void i_click_on_button(String buttonName) {
        switch (buttonName) {
            case "Add to cart":
                homePage.clickAddToCart();
                break;
            case "Place Order":
                homePage.clickPlaceOrder();
                break;
            case "Purchase":
                homePage.clickPurchase();
                break;
        }
    }

    @Then("I should see {string} confirmation")
    public void i_should_see_confirmation(String expectedConfirmation) {
        if (expectedConfirmation.contains("Product added")) {
            String alertText = homePage.getAlertText();
            assertThat(alertText)
                    .as("Confirmation should contain 'Product added'")
                    .contains("Product added");
        } else if (expectedConfirmation.contains("Thank you for your purchase!")) {
            assertThat(homePage.isPurchaseConfirmationVisible())
                    .as("Purchase confirmation should be visible")
                    .isTrue();
        }
    }

    @When("I click on logout")
    public void i_click_on_logout() {
        loginPage.clickLogout();
    }

    @Then("I should be logged out successfully")
    public void i_should_be_logged_out_successfully() {
        assertThat(loginPage.isLoggedOut())
                .as("User should be logged out successfully")
                .isTrue();
    }

    @Then("I should see {string} error message")
    public void i_should_see_error_message(String expectedError) {
        String alertText = loginPage.getAlertText();
        assertThat(alertText)
                .as("Error message should match expected")
                .isEqualTo(expectedError);
    }

    @When("I navigate to cart")
    public void i_navigate_to_cart() {
        homePage.navigateToCart();
    }

    @Then("I should see the product in cart")
    public void i_should_see_the_product_in_cart() {
        assertThat(homePage.isProductInCart())
                .as("Product should be in cart")
                .isTrue();
    }

    @When("I fill the order form with following details:")
    public void i_fill_the_order_form_with_following_details(DataTable dataTable) {
        List<Map<String, String>> data = dataTable.asMaps(String.class, String.class);
        Map<String, String> orderData = new HashMap<>();

        for (Map<String, String> row : data) {
            orderData.put(row.get("field"), row.get("value"));
        }

        homePage.fillOrderForm(orderData);
    }

    @Then("I should see order details")
    public void i_should_see_order_details() {
        assertThat(homePage.areOrderDetailsVisible())
                .as("Order details should be visible")
                .isTrue();
    }
}