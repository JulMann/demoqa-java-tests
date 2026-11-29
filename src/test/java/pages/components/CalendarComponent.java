package pages.components;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;

public class CalendarComponent {

    private final SelenideElement monthSelect = $(".react-datepicker__month-select");
    private final SelenideElement yearSelect = $(".react-datepicker__year-select");
    private SelenideElement getDay(String day) {
        return $(String.format(".react-datepicker__day--0%s:not(.react-datepicker__day--outside-month)", day));
    }

    public void setDate(String month, String year, String day) {
        monthSelect.selectOption(month);
        yearSelect.selectOptionByValue(year);
        getDay(day).click();
    }

}
