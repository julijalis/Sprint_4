package tests;

import base.BaseTest;
import org.junit.Test;

public class ShowsCorrectTextTest extends BaseTest {


    @Test
    public void questionsWhenClickArrowAppearedTextIsCorrect() {
        mainPage.clickArrowOfQuestion();
        mainPage.checkText();
    }

}
