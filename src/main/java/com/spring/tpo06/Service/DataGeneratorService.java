package com.spring.tpo06.Service;

import com.spring.tpo06.Model.DataDTO;
import com.spring.tpo06.Model.Person;
import com.spring.tpo06.Model.Translator;
import net.datafaker.Faker;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class DataGeneratorService {
    private Faker faker;

    public String setLanguage(String language) {
        switch (language.toLowerCase()) {
            case "english": faker = new Faker(); return null;
            case "spanish": faker = new Faker(new Locale("es")); return null;
            case "french": faker = new Faker(new Locale("fr")); return null;
            case "german": faker = new Faker(new Locale("de")); return null;
            case "italian": faker = new Faker(new Locale("it")); return null;
            case "russian": faker = new Faker(new Locale("ru")); return null;
            case "chinese": faker = new Faker(new Locale("zh")); return null;
            case "japanese": faker = new Faker(new Locale("ja")); return null;
            case "polish": faker = new Faker(new Locale("pl")); return null;
            case "portuguese": faker = new Faker(new Locale("pt")); return null;
            default:
                faker = new Faker();
                return "Unsupported language '" + language + "'. Defaulted to English.";
        }
    }

    public DataDTO generate(int numOfEntries, String language, List<String> additionalFields) {
        String warning = setLanguage(language);
        List<Person> persons = new ArrayList<>();

        for (int i = 0; i < numOfEntries; i++) {
            String firstName = faker.name().firstName();
            String lastName = faker.name().lastName();
            String birthDate = faker.timeAndDate().birthday("dd/MM/yyyy");

            Person person = new Person(firstName, lastName, birthDate);

            if (additionalFields.contains("gender")) person.setGender(faker.demographic().sex());
            if (additionalFields.contains("address")) person.setAddress(faker.address().fullAddress());
            if (additionalFields.contains("university")) person.setUniversity(faker.university().name());
            if (additionalFields.contains("country")) person.setCountry(faker.country().name());
            if (additionalFields.contains("job")) person.setJob(faker.job().title());
            if (additionalFields.contains("phone")) person.setPhoneNumber(faker.phoneNumber().cellPhone());
            if (additionalFields.contains("company")) person.setCompany(faker.company().name());
            if (additionalFields.contains("email")) person.setEmail(faker.internet().emailAddress());

            persons.add(person);
        }

        DataDTO dto = new DataDTO(persons, additionalFields, language);
        dto.setWarningMessage(warning);

        Map<String, String> localizedHeaders = new LinkedHashMap<>();
        localizedHeaders.put("firstName", Translator.translate("firstName", language));
        localizedHeaders.put("lastName", Translator.translate("lastName", language));
        localizedHeaders.put("birthDate", Translator.translate("birthDate", language));

        for (String field : additionalFields) {
            localizedHeaders.put(field, Translator.translate(field, language));
        }

        dto.setLocalizedHeaders(localizedHeaders);
        return dto;
    }
}
