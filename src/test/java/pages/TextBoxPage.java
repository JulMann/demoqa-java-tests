package pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class TextBoxPage {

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

    public TextBoxPage openPage() {
        open("/text-box");
        return this;
    }

    public TextBoxPage submitForm() {
        submitButton.click();
        return this;
    }

    public TextBoxPage enterUserName(String value) {
        userNameInput.setValue(value);
        return this;
    }

    public TextBoxPage enterUserEmail(String value) {
        userEmailInput.setValue(value);
        return this;
    }

    public TextBoxPage enterCurrentAddress(String value) {
        currentAddressInput.setValue(value);
        return this;
    }

    public TextBoxPage enterPermanentAddress(String value) {
        permanentAddressInput.setValue(value);
        return this;
    }

    public TextBoxPage shouldShowAllSubmittedData(String userName, String userEmail, String currentAddress, String permanentAddress) {
        outputName.shouldHave(text(userName));
        outputEmail.shouldHave(text(userEmail));
        outputCurrentAddress.shouldHave(text(currentAddress));
        outputPermanentAddress.shouldHave(text(permanentAddress));
        return this;
    }

    public TextBoxPage shouldShowSubmittedName(String expectedName) {
        String expected = "Name: " + expectedName;
        outputName.shouldHave(text(expected));
        return this;
    }

}
