package com.travel.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class FlightSearchPage {
    private WebDriver driver;

    // Locators
    private By sourceInput = By.id("source");
    private By destinationInput = By.id("destination");
    private By dateInput = By.id("date");
    private By searchButton = By.id("search");

    public FlightSearchPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterSource(String source) {
        WebElement sourceElement = driver.findElement(sourceInput);
        sourceElement.clear();
        sourceElement.sendKeys(source);
    }

    public void enterDestination(String destination) {
        WebElement destinationElement = driver.findElement(destinationInput);
        destinationElement.clear();
        destinationElement.sendKeys(destination);
    }

    public void selectDate(String date) {
        WebElement dateElement = driver.findElement(dateInput);
        dateElement.clear();
        dateElement.sendKeys(date);
    }

    public void clickSearch() {
        driver.findElement(searchButton).click();
    }
}