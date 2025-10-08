package com.spring.tpo06.Model;

import java.util.HashMap;
import java.util.Map;

public class Translator {
    private static final Map<String, Map<String, String>> translations = new HashMap<>();

    static {
        Map<String, String> english = Map.ofEntries(
                Map.entry("firstName", "First Name"),
                Map.entry("lastName", "Last Name"),
                Map.entry("birthDate", "Birth Date"),
                Map.entry("gender", "Gender"),
                Map.entry("address", "Address"),
                Map.entry("university", "University"),
                Map.entry("country", "Country"),
                Map.entry("job", "Job"),
                Map.entry("phone", "Phone Number"),
                Map.entry("company", "Company"),
                Map.entry("email", "Email")
        );

        Map<String, String> spanish = Map.ofEntries(
                Map.entry("firstName", "Nombre"),
                Map.entry("lastName", "Apellido"),
                Map.entry("birthDate", "Fecha de Nacimiento"),
                Map.entry("gender", "Género"),
                Map.entry("address", "Dirección"),
                Map.entry("university", "Universidad"),
                Map.entry("country", "País"),
                Map.entry("job", "Trabajo"),
                Map.entry("phone", "Número de Teléfono"),
                Map.entry("company", "Empresa"),
                Map.entry("email", "Correo Electrónico")
        );

        Map<String, String> french = Map.ofEntries(
                Map.entry("firstName", "Prénom"),
                Map.entry("lastName", "Nom"),
                Map.entry("birthDate", "Date de Naissance"),
                Map.entry("gender", "Genre"),
                Map.entry("address", "Adresse"),
                Map.entry("university", "Université"),
                Map.entry("country", "Pays"),
                Map.entry("job", "Emploi"),
                Map.entry("phone", "Numéro de Téléphone"),
                Map.entry("company", "Entreprise"),
                Map.entry("email", "Email")
        );

        Map<String, String> german = Map.ofEntries(
                Map.entry("firstName", "Vorname"),
                Map.entry("lastName", "Nachname"),
                Map.entry("birthDate", "Geburtsdatum"),
                Map.entry("gender", "Geschlecht"),
                Map.entry("address", "Adresse"),
                Map.entry("university", "Universität"),
                Map.entry("country", "Land"),
                Map.entry("job", "Beruf"),
                Map.entry("phone", "Telefonnummer"),
                Map.entry("company", "Firma"),
                Map.entry("email", "E-Mail")
        );

        Map<String, String> italian = Map.ofEntries(
                Map.entry("firstName", "Nome"),
                Map.entry("lastName", "Cognome"),
                Map.entry("birthDate", "Data di Nascita"),
                Map.entry("gender", "Genere"),
                Map.entry("address", "Indirizzo"),
                Map.entry("university", "Università"),
                Map.entry("country", "Paese"),
                Map.entry("job", "Lavoro"),
                Map.entry("phone", "Numero di Telefono"),
                Map.entry("company", "Azienda"),
                Map.entry("email", "Email")
        );

        Map<String, String> russian = Map.ofEntries(
                Map.entry("firstName", "Имя"),
                Map.entry("lastName", "Фамилия"),
                Map.entry("birthDate", "Дата рождения"),
                Map.entry("gender", "Пол"),
                Map.entry("address", "Адрес"),
                Map.entry("university", "Университет"),
                Map.entry("country", "Страна"),
                Map.entry("job", "Работа"),
                Map.entry("phone", "Телефон"),
                Map.entry("company", "Компания"),
                Map.entry("email", "Электронная почта")
        );

        Map<String, String> chinese = Map.ofEntries(
                Map.entry("firstName", "名字"),
                Map.entry("lastName", "姓氏"),
                Map.entry("birthDate", "出生日期"),
                Map.entry("gender", "性别"),
                Map.entry("address", "地址"),
                Map.entry("university", "大学"),
                Map.entry("country", "国家"),
                Map.entry("job", "工作"),
                Map.entry("phone", "电话号码"),
                Map.entry("company", "公司"),
                Map.entry("email", "电子邮件")
        );

        Map<String, String> japanese = Map.ofEntries(
                Map.entry("firstName", "名"),
                Map.entry("lastName", "姓"),
                Map.entry("birthDate", "生年月日"),
                Map.entry("gender", "性別"),
                Map.entry("address", "住所"),
                Map.entry("university", "大学"),
                Map.entry("country", "国"),
                Map.entry("job", "仕事"),
                Map.entry("phone", "電話番号"),
                Map.entry("company", "会社"),
                Map.entry("email", "メールアドレス")
        );

        Map<String, String> polish = Map.ofEntries(
                Map.entry("firstName", "Imię"),
                Map.entry("lastName", "Nazwisko"),
                Map.entry("birthDate", "Data Urodzenia"),
                Map.entry("gender", "Płeć"),
                Map.entry("address", "Adres"),
                Map.entry("university", "Uniwersytet"),
                Map.entry("country", "Kraj"),
                Map.entry("job", "Praca"),
                Map.entry("phone", "Numer Telefonu"),
                Map.entry("company", "Firma"),
                Map.entry("email", "E-mail")
        );

        Map<String, String> portuguese = Map.ofEntries(
                Map.entry("firstName", "Nome"),
                Map.entry("lastName", "Sobrenome"),
                Map.entry("birthDate", "Data de Nascimento"),
                Map.entry("gender", "Gênero"),
                Map.entry("address", "Endereço"),
                Map.entry("university", "Universidade"),
                Map.entry("country", "País"),
                Map.entry("job", "Trabalho"),
                Map.entry("phone", "Número de Telefone"),
                Map.entry("company", "Empresa"),
                Map.entry("email", "E-mail")
        );

        translations.put("english", english);
        translations.put("spanish", spanish);
        translations.put("french", french);
        translations.put("german", german);
        translations.put("italian", italian);
        translations.put("russian", russian);
        translations.put("chinese", chinese);
        translations.put("japanese", japanese);
        translations.put("polish", polish);
        translations.put("portuguese", portuguese);
    }

    public static String translate(String key, String language) {
        Map<String, String> langMap = translations.getOrDefault(language.toLowerCase(), translations.get("english"));
        return langMap.getOrDefault(key, key);
    }
}
