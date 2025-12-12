package com.travel.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import com.travel.base.BaseTest;
import com.travel.pages.HomePage;
import com.travel.pages.FlightSearchPage;
import com.travel.pages.FlightDetailsPage;

public class FlightSearchTest extends BaseTest {
    private HomePage homePage;
    private FlightSearchPage flightSearchPage;
    private FlightDetailsPage flightDetailsPage;

    @BeforeClass
    public void setUp() {
        WebDriver driver = initializeDriver();
        homePage = PageFactory.initElements(driver, HomePage.class);
        flightSearchPage = PageFactory.initElements(driver, FlightSearchPage.class);
        flightDetailsPage = PageFactory.initElements(driver, FlightDetailsPage.class);
        driver.get("URL_OF_TRAVEL_WEBSITE");
    }

    @Test(priority = 1)
    public void searchForFlights() {
        homePage.navigateToFlights();
        flightSearchPage.enterSource("New York");
        flightSearchPage.enterDestination("Los Angeles");
        flightSearchPage.selectDate("2023-12-15");
        flightSearchPage.clickSearch();
    }

    @Test(priority = 2)
    public void printFlightDetails() {
        flightDetailsPage.printCheapestFlightDetails();
        flightDetailsPage.printSecondCheapestFlightDetails();
    }

    @AfterClass
    public void tearDown() {
        closeBrowser();
    }
}