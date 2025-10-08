package com.spring.tpo06.Model;

import java.util.List;
import java.util.Map;

public class DataDTO {
    private List<Person> persons;
    private List<String> additionalFields;
    private String language;
    private String warningMessage;
    private Map<String, String> localizedHeaders;

    public DataDTO(List<Person> persons, List<String> additionalFields, String language) {
        this.persons = persons;
        this.additionalFields = additionalFields;
        this.language = language;
    }

    public List<Person> getPersons() {
        return persons;
    }

    public void setPersons(List<Person> persons) {
        this.persons = persons;
    }

    public List<String> getAdditionalFields() {
        return additionalFields;
    }

    public void setAdditionalFields(List<String> additionalFields) {
        this.additionalFields = additionalFields;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public String getWarningMessage() {
        return warningMessage;
    }

    public void setWarningMessage(String warningMessage) {
        this.warningMessage = warningMessage;
    }

    public Map<String, String> getLocalizedHeaders() {
        return localizedHeaders;
    }

    public void setLocalizedHeaders(Map<String, String> localizedHeaders) {
        this.localizedHeaders = localizedHeaders;
    }
}
