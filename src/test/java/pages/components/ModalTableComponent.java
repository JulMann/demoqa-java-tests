package pages.components;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.empty;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;

public class ModalTableComponent {

    private final SelenideElement resultsTable = $(".table-responsive");
    private SelenideElement getValueCell(String fieldLabel) {
        return resultsTable.$(byText(fieldLabel)).parent().$$("td").get(1);
    }

    public void shouldShowValueFor(String field, String value) {
        resultsTable.$(byText(field)).parent()
                .shouldHave(text(value));
    }

    public void shouldShowEmptyValueFor(String field) {
        getValueCell(field).shouldHave(empty);
    }

}
