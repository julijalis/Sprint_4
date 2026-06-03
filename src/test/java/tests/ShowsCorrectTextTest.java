package tests;

import base.BaseTest;
import org.junit.Assert;
import org.junit.Test;

public class ShowsCorrectTextTest extends BaseTest {


    @Test
    public void questionsWhenClickArrowAppearedTextIsCorrect() {
        mainPage.clickArrowOfQuestion();
        boolean isTextCorrect = mainPage.checkText();

        Assert.assertTrue(isTextCorrect);
    }

}
