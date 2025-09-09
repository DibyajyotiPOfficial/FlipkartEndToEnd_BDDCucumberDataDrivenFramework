package com.StepDefinitions;

import com.BaseClass.Library;
import com.Pages.AddToCart_Page;
import com.ReusableFunctions.SeleniumReusable;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AddToCart_StepDefinitions extends Library {

	AddToCart_Page ap;
	SeleniumReusable sr;

	@Given("user can move to the login link")
	public void user_can_move_to_the_login_link() {

		ap = new AddToCart_Page(driver);
		ap.clickLoginBtn();
	}

	@When("User click on the flipkart plus zone")
	public void user_click_on_the_flipkart_plus_zone() {

		ap.clickFlipkartPlusZone();
	}

	@When("mouse hover to the Home & Furniture Link")
	public void mouse_hover_to_the_home_furniture_link() {

		ap.hoverOnHomeAndFurniture();
	}

	@When("Going to click the wall lamp")
	public void going_to_click_the_wall_lamp() {

		ap.clickWallLampLink();
	}

	@When("scroll down to the page and click one particular result")
	public void scroll_down_to_the_page_and_click_one_particular_result() {
		ap.clickSpecificLamp();
	}

	@When("enter delivery pincode and click the check link")
	public void enter_delivery_pincode_and_click_the_check_link() {
		
		ap.checkPincode();
		ap.checkTheCheckOption();
	}

	@Then("pincode should be checked and displayed and verify the titles.")
	public void pincode_should_be_checked_and_displayed_and_verify_the_titles() {

		sr = new SeleniumReusable(driver);
		ap.getCheckText();
		sr.screenshot("src/test/resources/Screenshots/AddToCart.png");
	}

}
