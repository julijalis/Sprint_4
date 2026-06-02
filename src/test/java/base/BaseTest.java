package base;

import org.junit.Rule;
import org.openqa.selenium.WebDriver;
import org.junit.Before;
import pageobjects.MainPage;
import driver.FactoryDriver;

public class BaseTest {
    @Rule
    public FactoryDriver factoryDriver = new FactoryDriver();

    protected WebDriver driver;
    protected MainPage mainPage;

    @Before
    public void setUp() {
        driver = factoryDriver.getDriver();

        mainPage = new MainPage(driver);
        mainPage.openPage();
        mainPage.acceptCookies();
    }
}
