import PageObjects.AboutRentPage;
import PageObjects.MainPage;
import PageObjects.ScooterForWhoPage;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openqa.selenium.WebDriver;
import javax.swing.*;
import static org.junit.Assert.assertTrue;

@RunWith(Parameterized.class)
public class OrderScooterTest {

    @Rule
    public FactoryDriver factoryDriver = new FactoryDriver();

    private final String name;
    private final String surname;
    private final String address;
    private final String metro;
    private final String phone;
    private final String date;
    private final String period;
    private final String color;
    private final String comment;
    private final boolean useTopButton;

    public OrderScooterTest(
            String name,
            String surname,
            String address,
            String metro,
            String phone,
            String date,
            String period,
            String color,
            String comment,
            boolean useTopButton
    ) {
        this.name = name;
        this.surname = surname;
        this.address = address;
        this.metro = metro;
        this.phone = phone;
        this.date = date;
        this.period = period;
        this.color = color;
        this.comment = comment;
        this.useTopButton = useTopButton;
    }

    @Parameterized.Parameters
    public static Object[][]data() {
        return new Object[][] {
                {"Юлия", "Абрамова", "Ленина 20", "Черкизовская", "89117776644", "15.06.2026", "двое суток", "черный жемчуг", "не звонить", true},
                {"Даниил", "Зуев", "Льва Толстого 30", "Сокольники", "89997776655", "13.07.2026", "шестеро суток", "серая безысходность", null, false},
        };
    }

    @Test
    public void orderScooterShowsSuccessfulPopup() {
        WebDriver driver = factoryDriver.getDriver();

        MainPage mainPage = new MainPage(driver);
        mainPage.openPage();
        mainPage.acceptCookies();

        ScooterForWhoPage whoPage;

        if (useTopButton) {
            whoPage = mainPage.clickTopOrderButton();
        } else {
            whoPage = mainPage.clickBottomOrderButton();
        }

        whoPage.fillName(name);
        whoPage.fillSurname(surname);
        whoPage.fillAddress(address);
        whoPage.chooseMetroStation(metro);
        whoPage.fillPhone(phone);

        AboutRentPage rentPage = whoPage.clickNextButton();

        rentPage.setDeliveryDate(date);
        rentPage.selectRentalPeriod(period);
        rentPage.selectColor(color);
        rentPage.setComment(comment);
        rentPage.clickOrderButton();
        rentPage.confirmOrder();

        assertTrue(rentPage.checkPopupSuccessfulOrderAppeared());
    }

}
