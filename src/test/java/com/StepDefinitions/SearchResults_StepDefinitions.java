package com.StepDefinitions;

import org.openqa.selenium.By;

import com.BaseClass.Library;
import com.Pages.SearchResults_Page;
import com.ReusableFunctions.SeleniumReusable;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class SearchResults_StepDefinitions extends Library {
	
	SearchResults_Page sp;
	SeleniumReusable sr;
	
	
	@Given("enter the search text in the search page")
	public void enter_the_search_text_in_the_search_page() {
		
		sp = new SearchResults_Page(driver);
		sp.enterSearchText("Men's Formal Shirt");
	}

	@When ("click on search icon from normal search")
	public void click_on_search_icon_from_normal_search() {
		sp.clickSearchIcon();
	}

	@Then("It should display the search result and get the titile and the price.")
	public void it_should_display_the_search_result_and_get_the_titile_and_the_price() {
		
		sr = new SeleniumReusable(driver);
		sr.screenshot("src/test/resources/Screenshots/SearchResultsPage.png");
		sr.MultipleGetText(driver.findElements(By.xpath("//a[@class='WKTcLC']/..")));
	}


}
