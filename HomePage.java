package com.travel.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
    private WebDriver driver;

    // Locators
    private By flightsSection = By.id("flights-section");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    // Method to navigate to the Flights section
    public void goToFlightsSection() {
        driver.findElement(flightsSection).click();
    }
}