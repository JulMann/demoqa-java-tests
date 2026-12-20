package tests;

import models.StateCity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pages.RegistrationFormPage;

import java.util.List;

import static java.lang.String.format;
import static testData.TestData.*;
import static utils.RandomUtils.*;


public class RegistrationFormTests extends TestBase {
    RegistrationFormPage registrationFormPage = new RegistrationFormPage();
    String userFirstName;
    String userLastName;
    String userEmailAddress;
    String userGender;
    String userNumber;
    int day;
    String month;
    String year;
    List<String> userSubject;
    List<String> userHobbies;
    String userCurrentAddress;
    StateCity userStateAndCity;

    @BeforeEach
    void prepareData() {
        userFirstName = getRandomFirstName();
        userLastName = getRandomLastName();
        userEmailAddress = getRandomUserEmail();
        userGender = getRandomGender();
        userNumber = getRandomUserNumber();
        day = getRandomDay();
        month = format("%s", getRandomMonth());
        year = format("%s", getRandomYear());
        userSubject = getRandomSubjects();
        userHobbies = getRandomHobbies();
        userCurrentAddress = getRandomAddress();
        userStateAndCity = getRandomStateAndCity();
   }

    @Test
    void successfulSubmissionAllFields() {

        registrationFormPage.openPage()
                .enterFirstName(userFirstName)
                .enterLastName(userLastName)
                .enterEmail(userEmailAddress)
                .setGender(userGender)
                .enterNumber(userNumber)
                .setDateOfBirth(year, month, day)
                .enterSubjects(userSubject)
                .setHobbies(userHobbies)
                .uploadPicture(PICTURE)
                .enterCurrentAddress(userCurrentAddress)
                .setState(userStateAndCity.state())
                .setCity(userStateAndCity.city())
                .submitForm()
                .shouldShowValidationState(VALIDATION_CLASS)
                .shouldShowModalTitle(MODAL_TITLE)
                .shouldShowSubmitData("Student Name", format("%s %s", userFirstName, userLastName))
                .shouldShowSubmitData("Student Email", userEmailAddress)
                .shouldShowSubmitData("Gender", userGender)
                .shouldShowSubmitData("Mobile", userNumber)
                .shouldShowSubmitData("Date of Birth", format("%s %s,%s", day, month, year))
                .shouldShowSubmitData("Subjects", String.join(", ", userSubject))
                .shouldShowSubmitData("Hobbies", String.join(", ", userHobbies))
                .shouldShowSubmitData("Picture", PICTURE)
                .shouldShowSubmitData("Address", userCurrentAddress)
                .shouldShowSubmitData("State and City", format("%s %s", userStateAndCity.state(), userStateAndCity.city()));
    }

    @Test
    void successfulSubmissionOnlyRequiredFields() {

        registrationFormPage.openPage()
                .enterFirstName(userFirstName)
                .enterLastName(userLastName)
                .setGender(userGender)
                .enterNumber(userNumber)
                .setDateOfBirth(year, month, day)
                .submitForm()
                .shouldShowValidationState(VALIDATION_CLASS)
                .shouldShowModalTitle(MODAL_TITLE)
                .shouldShowSubmitData("Student Name", format("%s %s", userFirstName, userLastName))
                .shouldShowSubmitEmptyData("Student Email")
                .shouldShowSubmitData("Gender", userGender)
                .shouldShowSubmitData("Mobile", userNumber)
                .shouldShowSubmitData("Date of Birth", format("%s %s,%s", day, month, year))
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
                .shouldShowRedBorderGender(userGender, BORDER_PROPERTY, RED_COLOR);

    }

    @Test
    void unsuccessfulSubmissionSpacesInsteadName() {

        registrationFormPage.openPage()
                .enterFirstName(WHITESPACE_STRING)
                .enterLastName(WHITESPACE_STRING)
                .setGender(userGender)
                .enterNumber(userNumber)
                .submitForm()
                .shouldShowValidationState(VALIDATION_CLASS)
                .shouldShowRedBorderFirstName(BORDER_PROPERTY, RED_COLOR)
                .shouldShowRedBorderLastName(BORDER_PROPERTY, RED_COLOR);

    }

    @Test
    void unsuccessfulSubmissionSpacesInsteadNumber() {

        registrationFormPage.openPage()
                .enterFirstName(userFirstName)
                .enterLastName(userLastName)
                .setGender(userGender)
                .enterNumber(WHITESPACE_STRING)
                .setDateOfBirth(year, month, day)
                .submitForm()
                .shouldShowValidationState(VALIDATION_CLASS)
                .shouldShowRedBorderUserNumber(BORDER_PROPERTY, RED_COLOR);

    }

    @Test
    void unsuccessfulSubmissionInvalidEmail() {

        registrationFormPage.openPage()
                .enterFirstName(userFirstName)
                .enterLastName(userLastName)
                .enterEmail(INVALID_EMAIL)
                .setGender(userGender)
                .enterNumber(userNumber)
                .setDateOfBirth(year, month, day)
                .submitForm()
                .shouldShowValidationState(VALIDATION_CLASS)
                .shouldShowRedBorderEmail(BORDER_PROPERTY, RED_COLOR);

    }

    @Test
    void unsuccessfulSubmissionInvalidName() {

        registrationFormPage.openPage()
                .enterFirstName(INVALID_FIRST_NAME)
                .enterLastName(INVALID_LAST_NAME)
                .setGender(userGender)
                .enterNumber(userNumber)
                .setDateOfBirth(year, month, day)
                .submitForm()
                .shouldShowValidationState(VALIDATION_CLASS)
                .shouldShowRedBorderFirstName(BORDER_PROPERTY, RED_COLOR)
                .shouldShowRedBorderLastName(BORDER_PROPERTY, RED_COLOR);

    }
}
