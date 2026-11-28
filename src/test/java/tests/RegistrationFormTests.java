package tests;

import org.junit.jupiter.api.Test;
import pages.RegistrationFormPage;

import static java.lang.String.format;
import static testData.TestData.*;

public class RegistrationFormTests extends TestBase {
    RegistrationFormPage registrationFormPage = new RegistrationFormPage();

    @Test
    void successfulSubmissionAllFields() {

        registrationFormPage.openPage()
                .enterFirstName(FIRST_NAME)
                .enterLastName(LAST_NAME)
                .enterEmail(USER_EMAIL)
                .setGender(GENDER.get(1))
                .enterNumber(USER_NUMBER)
                .setDateOfBirth(DATE_OF_BIRTH_MONTH, DATE_OF_BIRTH_YEAR, DATE_OF_BIRTH_DAY)
                .enterSubjects(SUBJECT)
                .setHobbies(HOBBIES)
                .uploadPicture(PICTURE)
                .enterCurrentAddress(CURRENT_ADDRESS)
                .setState(STATE_AND_CITIES.get(4).get(0))
                .setCity(STATE_AND_CITIES.get(4).get(1))
                .submitForm()
                .shouldShowValidationState(VALIDATION_CLASS)
                .shouldShowModalTitle(MODAL_TITLE)
                .shouldShowSubmitData("Student Name", format("%s %s", FIRST_NAME, LAST_NAME))
                .shouldShowSubmitData("Student Email", USER_EMAIL)
                .shouldShowSubmitData("Gender", GENDER.get(1))
                .shouldShowSubmitData("Mobile", USER_NUMBER)
                .shouldShowSubmitData("Date of Birth", format("%s %s,%s", DATE_OF_BIRTH_DAY, DATE_OF_BIRTH_MONTH, DATE_OF_BIRTH_YEAR))
                .shouldShowSubmitData("Subjects", String.join(", ", SUBJECT))
                .shouldShowSubmitData("Hobbies", String.join(", ", HOBBIES))
                .shouldShowSubmitData("Picture", PICTURE)
                .shouldShowSubmitData("Address", CURRENT_ADDRESS)
                .shouldShowSubmitData("State and City", format("%s %s", STATE_AND_CITIES.get(4).get(0), STATE_AND_CITIES.get(4).get(1)));
    }

    @Test
    void successfulSubmissionOnlyRequiredFields() {

        registrationFormPage.openPage()
                .enterFirstName(FIRST_NAME)
                .enterLastName(LAST_NAME)
                .setGender(GENDER.get(1))
                .enterNumber(USER_NUMBER)
                .setDateOfBirth(DATE_OF_BIRTH_MONTH, DATE_OF_BIRTH_YEAR, DATE_OF_BIRTH_DAY)
                .submitForm()
                .shouldShowValidationState(VALIDATION_CLASS)
                .shouldShowModalTitle(MODAL_TITLE)
                .shouldShowSubmitData("Student Name", format("%s %s", FIRST_NAME, LAST_NAME))
                .shouldShowSubmitEmptyData("Student Email")
                .shouldShowSubmitData("Gender", GENDER.get(1))
                .shouldShowSubmitData("Mobile", USER_NUMBER)
                .shouldShowSubmitData("Date of Birth", format("%s %s,%s", DATE_OF_BIRTH_DAY, DATE_OF_BIRTH_MONTH, DATE_OF_BIRTH_YEAR))
                .shouldShowSubmitEmptyData("Subjects")
                .shouldShowSubmitEmptyData("Hobbies")
                .shouldShowSubmitEmptyData("Picture")
                .shouldShowSubmitEmptyData("Address")
                .shouldShowSubmitEmptyData("State and City");

    }

    @Test
    void unsuccessfulSubmissionIncompleteForm() {

        registrationFormPage.openPage()
                .submitForm()
                .shouldShowValidationState(VALIDATION_CLASS)
                .shouldShowRedBorderFirstName(BORDER_PROPERTY, RED_COLOR)
                .shouldShowRedBorderLastName(BORDER_PROPERTY, RED_COLOR)
                .shouldShowRedBorderUserNumber(BORDER_PROPERTY, RED_COLOR)
                .shouldShowRedBorderGender(GENDER.get(0), BORDER_PROPERTY, RED_COLOR)
                .shouldShowRedBorderGender(GENDER.get(1), BORDER_PROPERTY, RED_COLOR)
                .shouldShowRedBorderGender(GENDER.get(2), BORDER_PROPERTY, RED_COLOR);

    }

    @Test
    void unsuccessfulSubmissionSpacesInsteadName() {

        registrationFormPage.openPage()
                .enterFirstName(ONLY_WHITESPACE_FIRST_NAME)
                .enterLastName(ONLY_WHITESPACE_LAST_NAME)
                .setGender(GENDER.get(0))
                .enterNumber(USER_NUMBER)
                .submitForm()
                .shouldShowValidationState(VALIDATION_CLASS)
                .shouldShowRedBorderFirstName(BORDER_PROPERTY, RED_COLOR)
                .shouldShowRedBorderLastName(BORDER_PROPERTY, RED_COLOR);

    }

    @Test
    void unsuccessfulSubmissionSpacesInsteadNumber() {

        registrationFormPage.openPage()
                .enterFirstName(FIRST_NAME)
                .enterLastName(LAST_NAME)
                .setGender(GENDER.get(1))
                .enterNumber(WHITESPACE_USER_NUMBER)
                .submitForm()
                .shouldShowValidationState(VALIDATION_CLASS)
                .shouldShowRedBorderUserNumber(BORDER_PROPERTY, RED_COLOR);

    }

    @Test
    void unsuccessfulSubmissionInvalidEmail() {

        registrationFormPage.openPage()
                .enterFirstName(FIRST_NAME)
                .enterLastName(LAST_NAME)
                .enterEmail(INVALID_USER_EMAIL)
                .setGender(GENDER.get(1))
                .enterNumber(USER_NUMBER)
                .setDateOfBirth(DATE_OF_BIRTH_MONTH, DATE_OF_BIRTH_YEAR, DATE_OF_BIRTH_DAY)
                .submitForm()
                .shouldShowValidationState(VALIDATION_CLASS)
                .shouldShowRedBorderEmail(BORDER_PROPERTY, RED_COLOR);

    }

    @Test
    void unsuccessfulSubmissionInvalidName() {

        registrationFormPage.openPage()
                .enterFirstName(INVALID_FIRST_NAME)
                .enterLastName(INVALID_LAST_NAME)
                .setGender(GENDER.get(1))
                .enterNumber(USER_NUMBER)
                .setDateOfBirth(DATE_OF_BIRTH_MONTH, DATE_OF_BIRTH_YEAR, DATE_OF_BIRTH_DAY)
                .submitForm()
                .shouldShowValidationState(VALIDATION_CLASS)
                .shouldShowRedBorderFirstName(BORDER_PROPERTY, RED_COLOR)
                .shouldShowRedBorderLastName(BORDER_PROPERTY, RED_COLOR);

    }
}
