package com.Pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.BaseClass.Library;
import com.ReusableFunctions.SeleniumReusable;

public class AddToCart_Page extends Library {

	SeleniumReusable sr;

	public AddToCart_Page(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//span[text()='Login']")
	WebElement LoginBtn;

	@FindBy(xpath = "//li[text()='Flipkart Plus Zone']")
	WebElement flipkartPlusZoneLink;

	@FindBy(xpath = "//span[text()='Home & Furniture']")
	WebElement HomeAndFurniture;

	@FindBy(xpath = "//a[text()='Wall Lamp']")
	WebElement WallLampLink;

	@FindBy(xpath = "(//img[@alt='Whiteray Wallchiere Wall Lamp Without Bulb' and //a[text()='Whiteray Wallchiere Wall Lamp Without Bulb']])[1]")
	WebElement specificLampElement;

	@FindBy(xpath="//input[@placeholder='Enter Delivery Pincode']")
	WebElement pincodeInput;

	@FindBy(xpath = "//span[text()='Check']")
	WebElement checkElement;

	@FindBy(xpath = "//div[contains(text(),'Delivery by')]")
	WebElement pincodeCheckText;

	public void clickLoginBtn() {
		sr = new SeleniumReusable(driver);
		sr.mouseHover(LoginBtn);
	}

	public void clickFlipkartPlusZone() {
		sr.safeClick(flipkartPlusZoneLink);
	}

	public void hoverOnHomeAndFurniture() {
		sr.mouseHover(HomeAndFurniture);
	}

	public void clickWallLampLink() {
		sr.safeClick(WallLampLink);
	}

	public void clickSpecificLamp() {
		sr.safeClick(specificLampElement);
	}

	public void checkPincode() {
	    sr.windowHandling(); // Just switch to the child window

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    WebElement pincodeField = wait.until(ExpectedConditions.visibilityOfElementLocated(
	        By.xpath("//input[@placeholder='Enter Delivery Pincode']")
	    ));
	    pincodeField.sendKeys("560068");
	}

	public void checkTheCheckOption() {
		sr.safeClick(checkElement);
	}

	public void getCheckText() {

		String postCheckText = pincodeCheckText.getText();
		System.out.println(postCheckText);

	}

}
