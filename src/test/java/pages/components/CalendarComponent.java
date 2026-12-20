package pages.components;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;

public class CalendarComponent {

    private final SelenideElement monthSelect = $(".react-datepicker__month-select");
    private final SelenideElement yearSelect = $(".react-datepicker__year-select");
    private static final String DAY_SELECTOR = ".react-datepicker__day--%s:not(.react-datepicker__day--outside-month)";

    private SelenideElement getDay(int day) {
        return $(String.format(DAY_SELECTOR, String.format("%03d", day)));
    }

    public void setDate(String year, String month, int day) {
        yearSelect.selectOptionByValue(year);
        monthSelect.selectOption(month);
        getDay(day).click();
    }

}
