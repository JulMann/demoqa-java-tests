package tests;

import org.junit.jupiter.api.Test;
import pages.TextBoxPage;

import static testData.TestData.*;

public class TextBoxTests extends TestBase {
    TextBoxPage textBoxPage = new TextBoxPage();

    @Test
    void successfulSubmissionAllFields() {

        textBoxPage.openPage()
                .enterUserName(USER_NAME)
                .enterUserEmail(USER_EMAIL)
                .enterCurrentAddress(CURRENT_ADDRESS)
                .enterPermanentAddress(PERMANENT_ADDRESS)
                .submitForm()
                .shouldShowAllSubmittedData(USER_NAME, USER_EMAIL, CURRENT_ADDRESS, PERMANENT_ADDRESS);

    }

    @Test
    void trimsExtraSpacesInNameField() {
        textBoxPage.openPage()
                .enterUserName(USER_NAME_WHITESPACES)
                .submitForm()
                .shouldShowSubmittedName(USER_NAME);

    }
}
