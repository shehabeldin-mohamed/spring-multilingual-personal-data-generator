# MultilingualPersonalDataGenerator

**MultilingualPersonalDataGenerator** is a Java Spring Boot web application that generates realistic personal data — such as names, emails, addresses, and phone numbers — in **10 different languages**, using Thymeleaf for the web interface.

The project utilizes the [`Faker`](https://github.com/DiUS/java-faker) library for multilingual data generation.  
Users can select a language and specific data fields through a simple web form to instantly view localized fake personal data.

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

## Features
- Generate localized personal data in 10 languages  
- Interactive Thymeleaf web interface  
- Choose which fields to include (name, email, address, phone, etc.)  
- Built with Spring Boot (MVC pattern)  
- Clean and minimal design for quick testing and demonstrations  

---

## Tech Stack
- **Java 17+**
- **Spring Boot**
- **Thymeleaf**
- **[java-faker](https://github.com/DiUS/java-faker)** (GitHub Faker library)
- **Maven**

---

##  How It Works
1. **Clone the repository**
   ```bash
   git clone https://github.com/shehabeldin-mohamed/MultlingualPersonalDataGenerator.git
2. Run the application.  
3. Open the web interface at: http://localhost:8080/MainPage
4. Type or select a language in the text box (e.g., English, Spanish, French,etc..).  
5. Choose which personal data fields to generate.  
6. Click **Generate**.  
7. The application will display realistic, randomly generated personal data in the selected language.
