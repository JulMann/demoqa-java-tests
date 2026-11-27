package pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class TextBoxPage {

    // Elements
    private SelenideElement userNameInput = $("#userName");
    private SelenideElement userEmailInput = $("#userEmail");
    private SelenideElement currentAddressInput = $("#currentAddress");
    private SelenideElement permanentAddressInput = $("#permanentAddress");
    private SelenideElement submitButton = $("#submit");
    private SelenideElement outputResults = $("#output");
    private SelenideElement outputName = outputResults.$("#name");
    private SelenideElement outputEmail = outputResults.$("#email");
    private SelenideElement outputCurrentAddress = outputResults.$("#currentAddress");
    private SelenideElement outputPermanentAddress = outputResults.$("#permanentAddress");


    // Actions
    public void openPage() {
        open("/text-box");
    }

    public void submitForm() {
        submitButton.click();
    }

    public void scrollIntoView() {
        outputResults.scrollTo();
    }

    public void enterUserName(String value) {
        userNameInput.setValue(value);
    }

    public void enterUserEmail(String value) {
        userEmailInput.setValue(value);
    }

    public void enterCurrentAddress(String value) {
        currentAddressInput.setValue(value);
    }

    public void enterPermanentAddress(String value) {
        permanentAddressInput.setValue(value);
    }

    public void shouldShowAllSubmittedData(String userName, String userEmail,
                                           String currentAddress, String permanentAddress) {
        outputName.shouldHave(text(userName));
        outputEmail.shouldHave(text(userEmail));
        outputCurrentAddress.shouldHave(text(currentAddress));
        outputPermanentAddress.shouldHave(text(permanentAddress));
    }

    public void shouldShowSubmittedName(String expectedName) {
        String expected = "Name: " + expectedName;
        outputName.shouldHave(text(expected));
    }

}
