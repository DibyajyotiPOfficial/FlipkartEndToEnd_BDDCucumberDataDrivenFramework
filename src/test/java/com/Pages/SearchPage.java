package com.Pages;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.ReusableFunctions.SeleniumReusable;
import com.utilities.ExcelUtility;

public class SearchPage {

    private WebDriver driver;
    private SeleniumReusable sr;

    public SearchPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        sr = new SeleniumReusable(driver);
    }

    // Locators
    @FindBy(xpath = "//button[contains(text(),'✕')]")
    WebElement closePopup;

    @FindBy(xpath = "//div[@id='container']")
    WebElement searchResult;

    @FindBy(xpath = "//input[@name='q']")
    WebElement searchText;

    @FindBy(xpath = "//html[@lang='en-IN']")
    WebElement homePage;

    @FindBy(xpath = "//div[@id='container']//div[@class='col col-7-12']")
    List<WebElement> entireResult;
    
    @FindBy(xpath = "//*[@id=\"container\"]/div/div[3]")
    WebElement homePageMobile;

    // Actions
    public void closePopupIfPresent() {
        try {
            if (closePopup.isDisplayed()) {
                closePopup.click();
                System.out.println("Popup closed successfully");
            }
        } catch (Exception e) {
            System.out.println("No popup displayed");
        }
    }

    public void search(String text) {
        sr.EnterValue(searchText, text);
    }

    public void clickSearch() {
        searchText.sendKeys(Keys.ENTER);
    }

    public void homescreen() {
        System.out.println(homePage.isDisplayed());
    }

    public void result() {
        System.out.println(searchResult.isDisplayed());
        System.out.println(driver.getTitle());
    }

    public void allMobileText() {
        sr.MultipleGetText(entireResult);
    }

    public void thirdMobile() {
        if (entireResult.size() >= 3) {
            WebElement third = entireResult.get(2);
            System.out.println("The third mobile is: " + third.getText());
        } else {
            System.out.println("Less than 3 results found!");
        }
    }
    public void  SearchWithExcel() throws IOException {
    	
    	ExcelUtility excel = new ExcelUtility();
    	for (int i = 1; i < 6; i++) {
			sr.EnterValue(searchText, excel.excelRead("Sheet1", i, 0));
			searchText.sendKeys(Keys.ENTER);
			if (homePageMobile.isDisplayed()) {
				excel.excelWrite("Sheet1", i, 1, "PASS");
				
			} else {
				excel.excelWrite("Sheet1", i, 1, "FAIL");
			}
			sr.navigateBack();
		}
    }
}
