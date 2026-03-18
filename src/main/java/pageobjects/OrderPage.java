package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class OrderPage {
    private final WebDriver driver;

    private final By firstNameField = By.xpath(".//input[@placeholder='* Имя']");
    private final By lastNameField = By.xpath(".//input[@placeholder='* Фамилия']");
    private final By addressField = By.xpath(".//input[@placeholder='* Адрес: куда привезти заказ']");
    private final By metroStationField = By.xpath(".//input[@placeholder='* Станция метро']");
    private final By phoneField = By.xpath(".//input[@placeholder='* Телефон: на него позвонит курьер']");
    // ОШИБКА БЫЛА ТУТ: className не ест пробелы. Исправлено на XPath.
    private final By nextButton = By.xpath("//button[text()='Далее']");

    private final By dateField = By.xpath(".//input[@placeholder='* Когда привезти самокат']");
    private final By rentalPeriodField = By.className("Dropdown-placeholder");
    private final By commentField = By.xpath(".//input[@placeholder='Комментарий для курьера']");
    // ОШИБКА БЫЛА ТУТ: не хватало закрывающей скобки ]
    private final By orderButton = By.xpath("//div[contains(@class, 'Order_Buttons')]//button[text()='Заказать']");

    private final By confirmButton = By.xpath(".//button[text()='Да']");
    private final By orderPlacedHeader = By.xpath(".//div[contains(@class, 'Order_ModalHeader')]");

    public OrderPage(WebDriver driver) {
        this.driver = driver;
    }

    public void fillFirstForm(String name, String surname, String address, String metro, String phone) {
        driver.findElement(firstNameField).sendKeys(name);
        driver.findElement(lastNameField).sendKeys(surname);
        driver.findElement(addressField).sendKeys(address);

        driver.findElement(metroStationField).click();
        // Динамический выбор метро
        driver.findElement(By.xpath(".//div[text()='" + metro + "']")).click();

        driver.findElement(phoneField).sendKeys(phone);
        driver.findElement(nextButton).click();
    }

    public void fillSecondForm(String date, String period, String color, String comment) {
        driver.findElement(dateField).sendKeys(date, Keys.ENTER);

        driver.findElement(rentalPeriodField).click();
        // Динамический выбор периода
        driver.findElement(By.xpath(".//div[@class='Dropdown-menu']/div[text()='" + period + "']")).click();

        // Исправлено: выбираем цвет по ID ("black" или "grey")
        if (color != null) {
            driver.findElement(By.id(color)).click();
        }

        driver.findElement(commentField).sendKeys(comment);
        driver.findElement(orderButton).click();
    }

    public void confirmOrder() {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.elementToBeClickable(confirmButton)).click();
    }

    public String getOrderConfirmationText() {
        return driver.findElement(orderPlacedHeader).getText();
    }
}