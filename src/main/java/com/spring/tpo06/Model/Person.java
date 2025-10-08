package com.spring.tpo06.Model;

public class Person {
    private String FirstName;
    private String LastName;
    private String BirthDate;

    private String Gender;
    private String Address;
    private String University;
    private String Country;
    private String Job;
    private String PhoneNumber;
    private String Company;
    private String Email;

    public Person(String firstName, String lastName, String birthDate) {
        FirstName = firstName;
        LastName = lastName;
        BirthDate = birthDate;
    }


    public String getFirstName() { return FirstName; }
    public void setFirstName(String firstName) { FirstName = firstName; }

    public String getLastName() { return LastName; }
    public void setLastName(String lastName) { LastName = lastName; }

    public String getBirthDate() { return BirthDate; }
    public void setBirthDate(String birthDate) { BirthDate = birthDate; }

    public String getGender(){ return Gender;}
    public void setGender(String gender){ Gender = gender; }

    public String getAddress() { return Address; }
    public void setAddress(String address) { Address = address; }

    public String getUniversity() { return University; }
    public void setUniversity(String university) { University = university; }

    public String getCountry() { return Country; }
    public void setCountry(String country) { Country = country; }

    public String getJob() { return Job; }
    public void setJob(String job) { Job = job; }

    public String getPhoneNumber() { return PhoneNumber; }
    public void setPhoneNumber(String phoneNumber) { PhoneNumber = phoneNumber; }

    public String getCompany() { return Company; }
    public void setCompany(String company) { Company = company; }

    public String getEmail() { return Email; }
    public void setEmail(String email) { Email = email; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Person{");
        sb.append("FirstName='").append(FirstName).append('\'');
        sb.append(", LastName='").append(LastName).append('\'');
        sb.append(", BirthDate='").append(BirthDate).append('\'');

        if(Gender != null) sb.append(", Gender='").append(Gender).append('\'');
        if (Address != null) sb.append(", Address='").append(Address).append('\'');
        if (University != null) sb.append(", University='").append(University).append('\'');
        if (Country != null) sb.append(", Country='").append(Country).append('\'');
        if (Job != null) sb.append(", Job='").append(Job).append('\'');
        if (PhoneNumber != null) sb.append(", PhoneNumber='").append(PhoneNumber).append('\'');
        if (Company != null) sb.append(", Company='").append(Company).append('\'');
        if (Email != null) sb.append(", Email='").append(Email).append('\'');

        sb.append('}');
        return sb.toString();
    }
}
