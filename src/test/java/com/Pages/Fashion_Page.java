package com.Pages;

import java.io.Serial;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.BaseClass.Library;
import com.ReusableFunctions.SeleniumReusable;

public class Fashion_Page extends Library {
	
	SeleniumReusable sr;
	
	public Fashion_Page(WebDriver driver) {
		
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(xpath="//span[text()='Fashion']")
	WebElement fashionLink;
	
	@FindBy(xpath="//a[text()='Kids']")
	WebElement kidsLink;
	
	@FindBy(xpath="//a[text()='Girls Dresses']")
	WebElement girlsDressesLink;
	
	@FindBy(xpath="//div[text()='Price -- Low to High']")
	WebElement priceLowToHigh;
	
	public void moveFashionLink() {
		sr = new SeleniumReusable(driver);
		sr.mouseHover(fashionLink);
		
	}
	public void moveKidsLink() {
		sr.mouseHover(kidsLink);
	}
	public void clickGirlsDresses() {
		sr.moveElement(girlsDressesLink);
		
	}
	public void clickPriceRange() {
		sr.safeClick(priceLowToHigh);
	}

}
