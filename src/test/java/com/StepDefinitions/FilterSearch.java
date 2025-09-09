package com.StepDefinitions;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.BaseClass.Library;
import com.Pages.Filter_Page;
import com.ReusableFunctions.SeleniumReusable;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

import java.time.Duration;

public class FilterSearch {

    Filter_Page fp;
    SeleniumReusable sr;
    WebDriverWait wait;

    private static final By showingLocator = By.xpath("//span[contains(text(),'Showing')]");

    public FilterSearch() {
        this.fp = new Filter_Page(Library.driver);
        this.sr = new SeleniumReusable(Library.driver);
        this.wait = new WebDriverWait(Library.driver, Duration.ofSeconds(10));
    }

    @And("Select maximum and minimum amount")
    public void select_maximum_and_minimum_amount() {
        System.out.println("!-----------------------------------------------!");
        String before_filter = Library.driver.findElement(showingLocator).getText();
        System.out.println("Before filtering: " + before_filter);

        // Apply filters
        fp.selectMinRange();
        wait.until(ExpectedConditions.visibilityOfElementLocated(showingLocator));

        fp.selectMaxRange();
        wait.until(ExpectedConditions.visibilityOfElementLocated(showingLocator));

        String after_filter = Library.driver.findElement(showingLocator).getText();
        System.out.println("After filtering: " + after_filter);
        System.out.println("!-----------------------------------------------!");
    }

    @Then("Select the brand")
    public void select_the_brand() {
        fp.selectBrand();
        wait.until(ExpectedConditions.visibilityOfElementLocated(showingLocator));
    }

    @Then("Select the RAM")
    public void select_the_ram() {
        fp.selectRam();
        wait.until(ExpectedConditions.visibilityOfElementLocated(showingLocator));
    }

    @Then("Select the battery capacity")
    public void select_the_battery_capacity() {
        fp.clickCapacity();
        wait.until(ExpectedConditions.visibilityOfElementLocated(showingLocator));
        fp.selectCapacityValue();
    }

    @Then("It should display the relevant result")
    public void it_should_display_the_relevant_result() {
        String results = Library.driver.findElement(showingLocator).getText();
        System.out.println("Final filtered results: " + results);
    }
}
