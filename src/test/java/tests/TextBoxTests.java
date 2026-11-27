package tests;

import org.junit.jupiter.api.Test;
import pages.TextBoxPage;

import static testData.TestData.*;


public class TextBoxTests extends TestBase {
    TextBoxPage textBoxPage = new TextBoxPage();

    @Test
    void successfulSubmissionAllFields() {
        textBoxPage.openPage();
        // Заполнение всех полей и отправка формы
        textBoxPage.enterUserName(USER_NAME);
        textBoxPage.enterUserEmail(USER_EMAIL);
        textBoxPage.enterCurrentAddress(CURRENT_ADDRESS);
        textBoxPage.enterPermanentAddress(PERMANENT_ADDRESS);
        textBoxPage.submitForm();

        // Проверка отображения отправленных данных
        textBoxPage.scrollIntoView();
        textBoxPage.shouldShowAllSubmittedData(USER_NAME, USER_EMAIL, CURRENT_ADDRESS, PERMANENT_ADDRESS);

    }

    @Test
    void trimsExtraSpacesInNameField() {
        textBoxPage.openPage();

        // Заполнение поля Name значением с лишними пробелами
        textBoxPage.enterUserName(USER_NAME_WHITESPACES);
        textBoxPage.submitForm();

        // Проверка отображения Name. Ожидание - лишние пробелы удалены
        textBoxPage.scrollIntoView();
        textBoxPage.shouldShowSubmittedName(USER_NAME);

    }
}
