package support;

import com.github.javafaker.Faker;

import java.util.Locale;

public class DataGenerator {

    private static final Faker faker = new Faker(new Locale("pt-BR"));

    public static String getNomeCompleto() {
        return faker.name().fullName();
    }

    public static String getTelefoneCelular() {
        return faker.phoneNumber().cellPhone();
    }

    public static String getNumeroApartamento() {
        return String.valueOf(faker.number().numberBetween(1, 999));
    }

    public static String getEmail() {
        return faker.internet().emailAddress();
    }

    public static String getPassword() {
        return faker.internet().password(8, 15, true, true, true);
    }
}
