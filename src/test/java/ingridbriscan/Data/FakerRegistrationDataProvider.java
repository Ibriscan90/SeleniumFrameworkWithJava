package ingridbriscan.Data;

import ingridbriscan.DTO.RegistrationData;
import ingridbriscan.DTO.RegistrationDataProvider;
import net.datafaker.Faker;
import java.time.Instant;

    public class FakerRegistrationDataProvider implements RegistrationDataProvider {
        private final Faker faker = new Faker();

        @Override
        public RegistrationData randomPositive() {
            String first = faker.name().firstName();
            String last = faker.name().lastName();
            String email = (first + "." + last + "." + Instant.now().toEpochMilli() + ".test@example.com").toLowerCase();
            String phone = faker.regexify("[1-9]{10}");
            String password = faker.internet().password(12, 16, true, true, true);
            String confirmPw = password;
            String gender = faker.bool().bool() ? "Male" : "Female";
            boolean is18 = true;

            return new RegistrationData(first, last, email, phone, password, confirmPw, gender, is18);
        }

        @Override
        public RegistrationData randomNegative() {
            String first = faker.name().firstName();
            String last = faker.name().lastName();
            String email = (first + "." + last + "." + Instant.now().toEpochMilli() + "+.test@example.com").toLowerCase();
            String phone = faker.regexify("[1-9]{9}");
            String password = faker.internet().password(12, 16, true, true, true);
            String confirmPw = password;
            String gender = faker.bool().bool() ? "Male" : "Female";
            boolean is18 = true;

            return new RegistrationData(first, last, email, phone, password, confirmPw, gender, is18);
        }
    }

