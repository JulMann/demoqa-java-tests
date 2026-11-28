package pages.components;

import static com.codeborne.selenide.Condition.empty;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;

public class ModalTableComponent {

    public void modalDataTable(String field, String value) {
        $(".table-responsive").$(byText(field)).parent()
                .shouldHave(text(value));
    }

    public void modalEmptyDataTable(String field) {
        $(".table-responsive").$(byText(field)).parent()
                .$$("td").get(1).shouldHave(empty);
    }
}
