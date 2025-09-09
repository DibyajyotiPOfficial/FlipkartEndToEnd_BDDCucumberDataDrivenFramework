package com.StepDefinitions;

import com.BaseClass.Library;
import com.Pages.Fashion_Page;
import com.ReusableFunctions.SeleniumReusable;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Fashion_StepDefinitions extends Library {

	Fashion_Page fp;
	SeleniumReusable sr;

	@Given("User to move to the fashion link")
	public void user_to_move_to_the_fashion_link() {
		
		System.out.println("Before clicking fashion link.");
		sr = new SeleniumReusable(driver);
		fp = new Fashion_Page(driver);
		fp.moveFashionLink();

	}

	@When("Cursor moves to the kids link")
	public void cursor_moves_to_the_kids_link() {
		fp.moveKidsLink();
	}

	@When("move to girls dress and click it.")
	public void move_to_girls_dress_and_click_it() {
		fp.clickGirlsDresses();
	}

	@When("click the price high to low link")
	public void click_the_price_high_to_low_link() {
		fp.clickPriceRange();
	}

	@Then("Dislay the relevant details and get the title")
	public void dislay_the_relevant_details_and_get_the_title() {
		System.out.println("Successfully landed on girls dresses page and clicked on price range");
	}

}
