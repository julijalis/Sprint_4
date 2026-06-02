package pageobjects;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ScooterForWhoPage {

    //имя
    private final By nameField  = By.xpath(".//input[@placeholder='* Имя']");

    //фамилия
    private final By surnameField  = By.xpath(".//input[@placeholder='* Фамилия']");

    //адрес
    private final By addressField  = By.xpath(".//input[@placeholder='* Адрес: куда привезти заказ']");

    //станция метро
    private final By metroField = By.className("select-search__input");

    //телефон
    private final By phoneField  = By.xpath(".//input[@placeholder='* Телефон: на него позвонит курьер']");

    //кнопка Далее
    private final By nextButton = By.xpath(".//button[text()='Далее']");

    //объект вебдрайвера
    private WebDriver driver;

    //конструктор, принимающий вебдрайвер
    public ScooterForWhoPage(WebDriver driver) {
        this.driver = driver;
    }

    //заполнить поле имя
    public void fillName (String name) {
        driver.findElement(nameField).sendKeys(name);
    }

    //заполнить поле фамилия
    public void fillSurname (String surname) {
        driver.findElement(surnameField).sendKeys(surname);
    }

    //заполнить поле адрес
    public void fillAddress (String address) {
        driver.findElement(addressField).sendKeys(address);
    }

    //выбрать станцию метро
    public void chooseMetroStation (String metro) {
        WebElement input = driver.findElement(metroField);
        input.click();
        input.sendKeys(metro);

        By option = By.xpath("//div[text()='" + metro + "']");

        WebDriverWait wait = new WebDriverWait(driver, 5);
        wait.until(ExpectedConditions.elementToBeClickable(option)).click();
    }

    //заполнить поле телефон
    public void fillPhone (String phone) {
        driver.findElement(phoneField).sendKeys(phone);
    }

    //кликнуть на кнопку Далее
    public AboutRentPage clickNextButton() {
        driver.findElement(nextButton).click();
        return new AboutRentPage(driver);
    }

}
