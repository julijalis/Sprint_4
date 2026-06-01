import PageObjects.MainPage;
import org.junit.Rule;
import org.junit.Test;
import org.openqa.selenium.WebDriver;


public class ShowsCorrectTextTest {

    @Rule
    public
    FactoryDriver factoryDriver = new FactoryDriver();


    @Test
    public void questionsWhenClickArrowAppearedTextIsCorrect() {
        WebDriver driver = factoryDriver.getDriver();
        MainPage mainpage = new MainPage(driver);
        mainpage.openPage();
        mainpage.clickArrowOfQuestion();
        mainpage.checkText();
    }

}
