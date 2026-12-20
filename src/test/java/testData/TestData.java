package testData;

import models.StateCity;

import java.util.List;

public class TestData {
    public static final String VALIDATION_CLASS = "was-validated";
    public static final String MODAL_TITLE = "Thanks for submitting the form";
    public static final String PICTURE = "picture-homa.jpg";


    public static final String INVALID_FIRST_NAME = "-Ju1i@?!№**&";
    public static final String INVALID_LAST_NAME = "F";
    public static final String INVALID_EMAIL = "invalid@Email";
    public static final String WHITESPACE_STRING = "          ";

    public static final String[] GENDERS = {"Male", "Female", "Other"};
    public static final String[] MONTHS = {"January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"};

    public static final List<String> SUBJECT = List.of("Maths", "Computer Science", "Chemistry", "Physics", "Biology");
    public static final List<String> HOBBIES = List.of("Sports", "Reading", "Music");

    public static final List<StateCity> STATES_AND_CITIES =
            List.of(
                    new StateCity("NCR", "Delhi"),
                    new StateCity("NCR", "Gurgaon"),
                    new StateCity("NCR", "Noida"),
                    new StateCity("Uttar Pradesh", "Agra"),
                    new StateCity("Uttar Pradesh", "Lucknow"),
                    new StateCity("Uttar Pradesh", "Merrut"),
                    new StateCity("Haryana", "Karnal"),
                    new StateCity("Haryana", "Panipat"),
                    new StateCity("Rajasthan", "Jaipur"),
                    new StateCity("Rajasthan", "Jaiselmer")
            );

    public static final String BORDER_PROPERTY = "border-color";
    public static final String RED_COLOR = "rgb(220, 53, 69)";
}

