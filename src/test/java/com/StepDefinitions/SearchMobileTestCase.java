package com.StepDefinitions;

import java.io.IOException;

import com.BaseClass.Library;
import com.Pages.SearchPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import org.openqa.selenium.By;

public class SearchMobileTestCase extends Library {

    SearchPage sp;

    @Given("Launch the flipkart application")
    public void launch_the_flipkart_application() throws IOException {
        launchApplication();    // initializes driver
        sp = new SearchPage(driver);
    }

    @When("Close the pop-up")
    public void close_the_pop_up() {
        System.out.println("Page title: " + driver.getTitle());
        try {
            // Handle Flipkart login popup if visible
            driver.findElement(By.xpath("//button[contains(text(),'✕')]")).click();
            System.out.println("Popup closed successfully");
        } catch (Exception e) {
            System.out.println("No popup appeared");
        }
    }

    @Then("It should navigate to the home screen")
    public void it_should_navigate_to_the_home_screen() {
        sp.homescreen();
    }

    @Given("user enters text in the search field")
    public void user_enters_text_in_the_search_field() {
        sp.search("Mobile");
    }

    @When("user clicks the search button")
    public void user_clicks_the_search_button() {
        sp.clickSearch();
    }

    @Then("it should navigate to the search result page and display relevant details")
    public void it_should_navigate_to_the_search_result_page_and_display_relevant_details() {
        sp.result();
    }

    @Then("Extract the results and print in console")
    public void extract_the_results_and_print_in_console() {
        sp.allMobileText();
    }

    @Then("Print the third result and print it in the console.")
    public void print_the_third_result_and_print_it_in_the_console() {
        sp.thirdMobile();
    }
}
