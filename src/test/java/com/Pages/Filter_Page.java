package com.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import com.ReusableFunctions.SeleniumReusable;

public class Filter_Page {

    WebDriver driver;
    SeleniumReusable sr;

    public Filter_Page(WebDriver driver) {
        this.driver = driver;
        this.sr = new SeleniumReusable(driver);
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//option[@value='20000']")  
    WebElement minRange;

    @FindBy(xpath = "//option[@value='30000']")  
    WebElement maxRange;

    @FindBy(xpath = "//div[@class=\"XqNaEv\"]/following::div[text()='MOTOROLA']") 
    WebElement brandSamsung;

    @FindBy(xpath = "//div[text()='8 GB and Above']")    
    WebElement ram8GB;

    @FindBy(xpath = "//div[text()='4000 - 4999 mAh']") 
    WebElement batteryCapacity;

    // Methods
    public void selectMinRange() {
        sr.safeClick(minRange);
    }

    public void selectMaxRange() {
        sr.safeClick(maxRange);
    }

    public void selectBrand() {
        sr.safeClick(brandSamsung);
    }

    public void selectRam() {
        sr.safeClick(ram8GB);
    }

    public void clickCapacity() {
        sr.safeClick(batteryCapacity);
    }

    public void selectCapacityValue() {
        sr.safeClick(batteryCapacity);
    }
}
