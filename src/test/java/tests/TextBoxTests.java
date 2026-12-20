package tests;

import org.junit.jupiter.api.Test;
import pages.TextBoxPage;

import static java.lang.String.format;
import static utils.RandomUtils.*;

public class TextBoxTests extends TestBase {
    TextBoxPage textBoxPage = new TextBoxPage();

    @Test
    void successfulSubmissionAllFields() {
        String userName = getRandomUserName();
        String userEmail = getRandomUserEmail();
        String currentAddress = getRandomAddress();
        String permanentAddress = getRandomAddress();

        textBoxPage.openPage()
                .enterUserName(userName)
                .enterUserEmail(userEmail)
                .enterCurrentAddress(currentAddress)
                .enterPermanentAddress(permanentAddress)
                .submitForm()
                .shouldShowAllSubmittedData(userName, userEmail, currentAddress, permanentAddress);

    }

    @Test
    void trimsExtraSpacesInNameField() {
        String userName = getRandomUserName();
        String formatUserName = format("   %s   ", userName);

        textBoxPage.openPage()
                .enterUserName(formatUserName)
                .submitForm()
                .shouldShowSubmittedName(userName);

    }

}
