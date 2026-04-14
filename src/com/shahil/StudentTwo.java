package com.shahil;

import java.util.LinkedHashMap;
import java.util.Map;

public class StudentTwo {

    private String firstName;
    private String lastName;
    private String country;

    private Map<String, String> countryOptions;

    public StudentTwo() {
        countryOptions = new LinkedHashMap<>();

        countryOptions.put("India", "India");
        countryOptions.put("USA", "USA");
        countryOptions.put("UK", "UK");
        countryOptions.put("Germany", "Germany");
    }

    // getters and setters

    public Map<String, String> getCountryOptions() {
        return countryOptions;
    }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }
}