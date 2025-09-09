package com.StepDefinitions;

import com.BaseClass.Library;
import com.Pages.MultipleSearch;
import com.ReusableFunctions.SeleniumReusable;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Flipkart_MultipleSearchFunctionality extends Library {
	
	MultipleSearch ms;
	SeleniumReusable sr;

	@Given("Enter the {string} in the search field")
	public void enter_the_in_the_search_field(String searchText) {
		
		ms = new MultipleSearch(driver);
		ms.enterSearch(searchText);
	}

	@When("click the search button")
	public void click_the_search_button() {
		ms.clickSearch();
	}

	@Then("it should navigate to the specified page and display the results.")
	public void it_should_navigate_to_the_specified_page_and_display_the_results() {
		sr = new SeleniumReusable(driver);
		System.out.println(driver.getTitle());
		System.out.println("************************");
		sr.screenshot("src/test/resources/multiplesearch.png");
	}

}
