package pageobjects;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AboutRentPage {

    //когда привезти
    private final By dateToDeliverField = By.xpath(".//input[@placeholder='* Когда привезти самокат']");

    //срок аренды
    private final By rentalPeriodField = By.className("Dropdown-placeholder");

    //выбор цвета
    private final By blackColorCheckbox = By.xpath(".//label[for='black']");
    private final By greyColorCheckbox = By.xpath(".//label[for='grey']");

    //комментарий
    private final By commentField = By.xpath(".//input[@placeholder='Комментарий для курьера']");

    //кнопка Заказать
    private final By orderButton = By.xpath("//div[contains(@class,'Order_Buttons')]//button[text()='Заказать']");

    //попап подтверждения заказа
    private final By confirmationOrderPopup = By.xpath("//div[contains(@class,'Order_Modal__YZ-d3')]");

    //кнопка Да
    private final By yesButton = By.xpath(".//button[text()='Да']");

    //попап успешного заказа
    private final By popupSuccessfulOrder = By.xpath(".//div[text()='Заказ оформлен']");

    //объект вебдрайвера
    private WebDriver driver;

    //конструктор, принимающий вебдрайвер
    public AboutRentPage(WebDriver driver) {
        this.driver = driver;
    }

    //Выбрать дату Когда привезти
    public void setDeliveryDate(String data) {
        WebElement dateField = driver.findElement(dateToDeliverField);

        dateField.click();
        dateField.clear();
        dateField.sendKeys(data);
        dateField.sendKeys(Keys.ENTER);
    }

    //Выбрать срок аренды
    public void selectRentalPeriod(String period) {
        driver.findElement(rentalPeriodField).click();

        driver.findElement(By.xpath("//div[@class='Dropdown-option' and text()='" + period + "']")).click();
    }

    //Выбрать цвет
    public void selectColor(String color) {

        if (color.equals("black")) {
            driver.findElement(blackColorCheckbox).click();
        }

        if (color.equals("grey")) {
            driver.findElement(greyColorCheckbox).click();
        }
    }

    //Заполнить поле комментарий
    public void setComment (String comment) {
        driver.findElement(commentField).sendKeys(comment);
    }

    //Кликнуть на кнопку заказать
    public void clickOrderButton () {
        driver.findElement(orderButton).click();
    }

    //Подтвердить согласие на оформление заказа
    public void confirmOrder() {
        WebDriverWait wait = new WebDriverWait(driver, 15);

        wait.until(ExpectedConditions.visibilityOfElementLocated(confirmationOrderPopup));
        wait.until(ExpectedConditions.elementToBeClickable(yesButton)).click();
    }

    //появляется попап успешного заказа
    public boolean checkPopupSuccessfulOrderAppeared() {
        WebDriverWait wait = new WebDriverWait(driver, 10);

        return wait.until(ExpectedConditions.visibilityOfElementLocated(popupSuccessfulOrder)).isDisplayed();
    }
}
