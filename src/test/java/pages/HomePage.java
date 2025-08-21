package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.Alert;

import java.time.Duration;
import java.util.List;
import java.util.Map;

public class HomePage {
    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(linkText = "Phones")
    private WebElement phonesCategory;

    @FindBy(linkText = "Laptops")
    private WebElement laptopsCategory;

    @FindBy(linkText = "Monitors")
    private WebElement monitorsCategory;

    @FindBy(className = "hrefch")
    private List<WebElement> productLinks;

    @FindBy(linkText = "Add to cart")
    private WebElement addToCartButton;

    @FindBy(id = "cartur")
    private WebElement cartLink;

    @FindBy(xpath = "//button[@class='btn btn-success']")
    private WebElement placeOrderButton;

    @FindBy(id = "name")
    private WebElement nameField;

    @FindBy(id = "country")
    private WebElement countryField;

    @FindBy(id = "city")
    private WebElement cityField;

    @FindBy(id = "card")
    private WebElement cardField;

    @FindBy(id = "month")
    private WebElement monthField;

    @FindBy(id = "year")
    private WebElement yearField;

    @FindBy(xpath = "//button[@onclick='purchaseOrder()']")
    private WebElement purchaseButton;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public void navigateToHome() {
        driver.get("https://demoblaze.com/");
    }

    public boolean areProductCategoriesVisible() {
        try {
            return phonesCategory.isDisplayed() &&
                    laptopsCategory.isDisplayed() &&
                    monitorsCategory.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean areProductsDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOfAllElements(productLinks));
            return productLinks.size() > 0;
        } catch (Exception e) {
            return false;
        }
    }

    public void clickCategory(String categoryName) {
        WebElement category = wait.until(ExpectedConditions.elementToBeClickable(
                By.linkText(categoryName)));
        category.click();
        // Wait for products to load
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void clickFirstProduct() {
        wait.until(ExpectedConditions.visibilityOfAllElements(productLinks));
        if (!productLinks.isEmpty()) {
            productLinks.get(0).click();
        }
    }

    public void clickAddToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(addToCartButton));
        addToCartButton.click();
    }

    public String getAlertText() {
        try {
            Alert alert = wait.until(ExpectedConditions.alertIsPresent());
            String alertText = alert.getText();
            alert.accept();
            return alertText;
        } catch (Exception e) {
            return "";
        }
    }

    public void navigateToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(cartLink));
        cartLink.click();
    }

    public boolean isProductInCart() {
        try {
            WebElement cartTable = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//table[@class='table table-bordered table-hover table-striped']")));
            List<WebElement> cartItems = cartTable.findElements(By.xpath(".//tbody/tr"));
            return cartItems.size() > 0;
        } catch (Exception e) {
            return false;
        }
    }

    public void clickPlaceOrder() {
        wait.until(ExpectedConditions.elementToBeClickable(placeOrderButton));
        placeOrderButton.click();
    }

    public void fillOrderForm(Map<String, String> orderData) {
        wait.until(ExpectedConditions.visibilityOf(nameField));

        nameField.clear();
        nameField.sendKeys(orderData.get("name"));

        countryField.clear();
        countryField.sendKeys(orderData.get("country"));

        cityField.clear();
        cityField.sendKeys(orderData.get("city"));

        cardField.clear();
        cardField.sendKeys(orderData.get("card"));

        monthField.clear();
        monthField.sendKeys(orderData.get("month"));

        yearField.clear();
        yearField.sendKeys(orderData.get("year"));
    }

    public void clickPurchase() {
        wait.until(ExpectedConditions.elementToBeClickable(purchaseButton));
        purchaseButton.click();
    }

    public boolean isPurchaseConfirmationVisible() {
        try {
            WebElement confirmation = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//h2[contains(text(), 'Thank you for your purchase!')]")));
            return confirmation.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean areOrderDetailsVisible() {
        try {
            WebElement orderDetails = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//p[@class='lead text-muted ']")));
            return orderDetails.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}