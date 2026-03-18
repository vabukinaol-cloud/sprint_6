import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import pageobjects.MainPage;
import pageobjects.OrderPage;
import java.util.stream.Stream;

public class OrderTest {
    private WebDriver driver;

    @BeforeEach
    public void setup() {
        // Для Chrome (раскоментировать чтобы использовать Chrome и наоборот):
        // driver = new ChromeDriver();

        // Для Firefox (раскомментировать это чтобы проверить в Mozilla):
        driver = new FirefoxDriver();
    }
    @ParameterizedTest
    @MethodSource("orderData")
    public void testOrderFlow(boolean isTopButton, String name, String surname, String address, String metro, String phone, String date, String period, String color) {
        MainPage mainPage = new MainPage(driver);
        OrderPage orderPage = new OrderPage(driver);

        mainPage.open();
        if (isTopButton) {
            mainPage.clickTopOrderButton();
        } else {
            mainPage.clickBottomOrderButton();
        }

        orderPage.fillFirstForm(name, surname, address, metro, phone);
        orderPage.fillSecondForm(date, period, color, "Позвоните за час");
        orderPage.confirmOrder();

        String confirmationText = orderPage.getOrderConfirmationText();
        Assertions.assertTrue(confirmationText.contains("Заказ оформлен"), "Текст подтверждения не найден!");
    }

    static Stream<Arguments> orderData() {
        return Stream.of(
                Arguments.of(true, "Иван", "Иванов", "Лубянка 1", "Черкизовская", "89991112233", "20.03.2026", "сутки", "black"),
                Arguments.of(false, "Петр", "Петров", "Мира 10", "Сокольники", "89995554433", "25.03.2026", "двое суток", "grey")
        );
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}