# Overview

**SpringMultilingualPersonalDataGenerator** is a Java Spring Boot web application that generates realistic personal data — such as names, emails, addresses, and phone numbers — in **10 different languages**, using Thymeleaf for the web interface.

The project uses the [`Datafaker`](https://github.com/datafaker-net/datafaker) library for multilingual data generation.  
Users can select a language and specific data fields through a simple web form to instantly view localized fake personal data.

## Table of Contents
- [Features](#features)
- [Technologies Used](#technologies-used)
- [Supported Languages](#supported-languages)
- [Preview](#preview)
- [Installation Instructions](#installation-instructions)

---
## Features
- Generate localized personal data in 10 languages  
- Interactive Thymeleaf web interface  
- Choose which fields to include (name, email, address, phone, etc.)  
- Built with Spring Boot (MVC pattern)  
- Clean and minimal design for quick testing and demonstrations

---

## Technologies Used
- **Java 21**
- **Spring Boot(MVC)**
- **Thymeleaf**
- **[Datafaker](https://github.com/datafaker-net/datafaker)**
- **Gradle**

---

## Supported Languages
- English
- Spanish
- French
- German
- Italian
- Russian
- Chinese
- Japanese
- Polish
- Portuguese

---

## Preview

![MultilingualPersonalDataGenerator Screenshot](assets/MultilingualPersonalDataGenerator.png)
![DataGenerator_Output Screenshot](assets/DataGenrator_Output.png)

##  Installation Instructions
1. **Clone the repository**
```bash
git clone https://github.com/shehabeldin-mohamed/spring-multilingual-personal-data-generator.git
cd spring-multilingual-personal-data-generator
```
2. Run the application.  
3. Open the web interface at: http://localhost:8080/MainPage
4. Type or select a language in the text box (e.g., English, Spanish, French,etc..).  
5. Choose which personal data fields to generate.  
6. Click **Generate**.  
7. The application will display realistic, randomly generated personal data in the selected language.
