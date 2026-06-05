package pageobjects;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class MainPage {

    // Кнопка раскрытия вопросов по индексу (0–7)
    private By getQuestion(int index) {
        return By.id("accordion__heading-" + index);
    }

    // Панель с ответом вопросы по индексу (0–7)
    private By getAnswer(int index) {
        return By.id("accordion__panel-" + index);
    }

    //кнопка заказа вверху страницы
    private final By topOrderButton = By.className("Button_Button__ra12g");

    //кнопка заказа внизу страницы
    private final By bottomOrderButton = By.className("Button_Middle__1CSJM");

    //кнопка принятия кук
    private final By cookieButton = By.id("rcc-confirm-button");

    //объект вебдрайвера
    private WebDriver driver;

    //конструктор, принимающий вебдрайвер
    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    //метод открытия страницы
    public void openPage() {
        driver.get("https://qa-scooter.praktikum-services.ru/");
    }

    //метод клика по вопросу по индексу
    public void clickQuestion(int index) {
        WebElement element = driver.findElement(getQuestion(index));

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
        element.click();
    }

    //метод проверки текста ответа по индексу
    public boolean checkAnswerText(int index, String expectedText) {
        driver.findElement(getAnswer(index));

        WebDriverWait wait = new WebDriverWait(driver, 10);
        return wait.until(ExpectedConditions.textToBePresentInElementLocated(getAnswer(index), expectedText));
    }

    //метод клика на копку Заказать вверху страницы
    public ScooterForWhoPage clickTopOrderButton() {
        driver.findElement(topOrderButton).click();
        return new ScooterForWhoPage(driver);
    }

    //метод клика на кнопку Заказать внизу страницы
    public ScooterForWhoPage clickBottomOrderButton() {
        WebElement orderButton2 = driver.findElement(bottomOrderButton);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", orderButton2);
        orderButton2.click();
        return new ScooterForWhoPage(driver);
    }

    //метод принятия кук
    public void acceptCookies() {
        driver.findElement(cookieButton).click();
    }

}
