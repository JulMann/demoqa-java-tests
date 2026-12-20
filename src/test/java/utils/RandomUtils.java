package utils;

import com.github.javafaker.Faker;
import models.StateCity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

import static testData.TestData.*;

public class RandomUtils {

    public static final Faker FAKER = new Faker(new Locale("en"));
    public static final Faker FAKER_RU = new Faker(new Locale("ru"));

    public static String getRandomUserName() {
        return FAKER_RU.name().fullName();
    }

    public static String getRandomFirstName() {
        return FAKER_RU.name().firstName();
    }

    public static String getRandomLastName() {
        return FAKER_RU.name().lastName();
    }

    public static String getRandomUserEmail() {
        return FAKER.internet().emailAddress();
    }

    public static String getRandomGender() {
        return FAKER.options().option(GENDERS);
    }

    public static String getRandomUserNumber() {
        return FAKER_RU.phoneNumber().subscriberNumber(10);
    }

    public static int getRandomDay() {
        return FAKER.number().numberBetween(1, 29);
    }

    public static String getRandomMonth() {
        return FAKER.options().option(MONTHS);
    }

    public static int getRandomYear() {
        return FAKER.number().numberBetween(1950, 2026);
    }

    public static <T> List<T> getRandomSubList(List<T> list) {
        List<T> shuffled = new ArrayList<>(list);
        Collections.shuffle(shuffled);
        int size = list.size();
        int count = FAKER.number().numberBetween(0, size);

        return new ArrayList<>(shuffled.subList(0, count));
    }

    public static List<String> getRandomSubjects() {
        return getRandomSubList(SUBJECT);
    }

    public static List<String> getRandomHobbies() {
        return getRandomSubList(HOBBIES);
    }

    public static String getRandomAddress() {
        return FAKER_RU.address().fullAddress();
    }

    public static <T> T getRandomElement(List<T> list) {
        int size = list.size();
        int index = FAKER.number().numberBetween(0, size);
        List<T> shuffled = new ArrayList<>(list);
        Collections.shuffle(shuffled);

        return shuffled.get(index);
    }

    public static StateCity getRandomStateAndCity() {
        return getRandomElement(STATES_AND_CITIES);
    }

}
