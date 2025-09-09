package com.Pages;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.BaseClass.Library;
import com.ReusableFunctions.SeleniumReusable;

public class MultipleSearch extends Library {
	
	SeleniumReusable sr;

	public MultipleSearch(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);

	}
	
	@FindBy(xpath="//input[@name='q']")
	WebElement search;
	
	public void enterSearch(String searchText) {
		sr = new SeleniumReusable(driver);
		sr.EnterValue(search,searchText );
	}
	public void clickSearch() {
		search.sendKeys(Keys.ENTER);
		
	}

}
