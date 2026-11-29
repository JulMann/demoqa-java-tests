package pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import pages.components.CalendarComponent;
import pages.components.ModalTableComponent;

import java.util.List;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class RegistrationFormPage {

    CalendarComponent calendarComponent = new CalendarComponent();
    ModalTableComponent modalTableComponent = new ModalTableComponent();

    private SelenideElement userForm = $("#userForm");
    private SelenideElement firstName = $("#firstName");
    private SelenideElement lastName = $("#lastName");
    private SelenideElement email = $("#userEmail");
    private SelenideElement genderContainer = $("#genterWrapper");
    private SelenideElement userNumber = $("#userNumber");
    private SelenideElement currentAddress = $("#currentAddress");
    private SelenideElement calendarContainer = $("#dateOfBirthInput");
    private SelenideElement subjectsContainer = $("#subjectsInput");
    private SelenideElement subjectsAutoComplite = $(".subjects-auto-complete__menu");
    private SelenideElement hobbiesContainer = $("#hobbiesWrapper");
    private SelenideElement uploadPictureFile = $("#uploadPicture");
    private SelenideElement stateContainer = $("#react-select-3-input");
    private SelenideElement cityContainer = $("#react-select-4-input");
    private SelenideElement submitButton = $("#submit");
    private SelenideElement modalTitle = $("#example-modal-sizes-title-lg");

    public RegistrationFormPage openPage() {
        open("/automation-practice-form");
        return this;
    }

    public RegistrationFormPage submitForm() {
        submitButton.scrollTo().click();
        return this;
    }

    public RegistrationFormPage enterFirstName(String value) {
        firstName.setValue(value);
        return this;
    }

    public RegistrationFormPage enterLastName(String value) {
        lastName.setValue(value);
        return this;
    }

    public RegistrationFormPage enterEmail(String value) {
        email.setValue(value);
        return this;
    }

    public RegistrationFormPage setGender(String value) {
        genderContainer.$(byText(value)).click();
        return this;
    }

    public RegistrationFormPage enterNumber(String value) {
        userNumber.setValue(value);
        return this;
    }

    public RegistrationFormPage setDateOfBirth(String month, String year, String day) {
        calendarContainer.click();
        calendarComponent.setDate(month, year, day);
        return this;
    }

    public RegistrationFormPage enterSubjects(List<String> value) {
        for (String subject : value) {
            subjectsContainer.setValue(subject);
            subjectsAutoComplite.$(byText(subject)).shouldBe(visible).click();
        }
        return this;
    }

    public RegistrationFormPage setHobbies(List<String> value) {
        for (String hobbies : value) {
            hobbiesContainer.$(byText(hobbies)).click();
        }
        return this;
    }

    public RegistrationFormPage uploadPicture(String value) {
        uploadPictureFile.uploadFromClasspath(value);
        return this;
    }

    public RegistrationFormPage enterCurrentAddress(String value) {
        currentAddress.setValue(value);
        return this;
    }

    public RegistrationFormPage setState(String value) {
        stateContainer.setValue(value).pressEnter();
        return this;
    }

    public RegistrationFormPage setCity(String value) {
        cityContainer.setValue(value).pressEnter();
        return this;
    }


    public RegistrationFormPage shouldShowValidationState(String value) {
        userForm.shouldHave(Condition.cssClass(value));
        return this;
    }

    public RegistrationFormPage shouldShowRedBorderFirstName(String property, String color) {
        firstName.shouldHave(cssValue(property, color));
        return this;
    }

    public RegistrationFormPage shouldShowRedBorderLastName(String property, String color) {
        lastName.shouldHave(cssValue(property, color));
        return this;
    }

    public RegistrationFormPage shouldShowRedBorderEmail(String property, String color) {
        email.shouldHave(cssValue(property, color));
        return this;
    }

    public RegistrationFormPage shouldShowRedBorderUserNumber(String property, String color) {
        userNumber.shouldHave(cssValue(property, color));
        return this;
    }

    public RegistrationFormPage shouldShowRedBorderGender(String value, String property, String color) {
        genderContainer.$(byText(value)).shouldHave(cssValue(property, color));
        return this;
    }

    public RegistrationFormPage shouldShowModalTitle(String value) {
        modalTitle.shouldHave(text(value));
        return this;
    }

    public RegistrationFormPage shouldShowSubmitData(String field, String value) {
        modalTableComponent.shouldShowValueFor(field, value);
        return this;
    }

    public RegistrationFormPage shouldShowSubmitEmptyData(String field) {
        modalTableComponent.shouldShowEmptyValueFor(field);
        return this;
    }

}
