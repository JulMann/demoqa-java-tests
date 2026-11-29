package pages.components;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.empty;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;

public class ModalTableComponent {

    private final SelenideElement resultsTable = $(".table-responsive");
    private SelenideElement getValueCell(String fieldLabel) {
        return resultsTable.$(byText(fieldLabel)).sibling(0);
    }

    public void shouldShowValueFor(String field, String value) {
        getValueCell(field).shouldHave(text(value));
    }

    public void shouldShowEmptyValueFor(String field) {
        getValueCell(field).shouldHave(empty);
    }

}
