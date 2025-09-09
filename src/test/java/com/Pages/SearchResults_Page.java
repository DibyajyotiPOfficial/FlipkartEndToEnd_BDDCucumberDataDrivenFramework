package com.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.BaseClass.Library;
import com.ReusableFunctions.SeleniumReusable;

public class SearchResults_Page extends Library {

	SeleniumReusable sr;

	public SearchResults_Page(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//input[@name='q']")
	WebElement passTextToSearch;

	@FindBy(xpath = "//button[@title='Search for Products, Brands and More']")
	WebElement clickSearchIcon;
	
	

	public void enterSearchText(String Text) {
		sr = new SeleniumReusable(driver);
		sr.EnterValue(passTextToSearch, Text);
	}

	public void clickSearchIcon() {

		sr.safeClick(clickSearchIcon);
	}

}
