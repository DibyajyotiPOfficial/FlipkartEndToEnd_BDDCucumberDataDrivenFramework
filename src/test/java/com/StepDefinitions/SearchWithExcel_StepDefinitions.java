package com.StepDefinitions;

import java.io.IOException;

import com.BaseClass.Library;
import com.Pages.SearchPage;
import com.ReusableFunctions.SeleniumReusable;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class SearchWithExcel_StepDefinitions extends Library{
	
	SearchPage sp;
	SeleniumReusable sr;

	@Given("Enter search text in the search field")
	public void enter_search_text_in_the_search_field() throws IOException {
	sp = new SearchPage(driver);
	sp.SearchWithExcel();
	}

	@When("click on search icon from excel data")
	public void click_on_search_icon_from_excel_data() {
		sp.clickSearch();
	}

	@Then("Relevant results should be displayed")
	public void relevant_results_should_be_displayed() {
		sr = new SeleniumReusable(driver);
		sr.pageTitle();
		
	}

}
