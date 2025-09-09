package com.ReusableFunctions;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter;

import io.cucumber.java.Scenario;

public class SeleniumReusable {

	WebDriver driver;
	WebDriverWait wait;
	Actions act;

	public SeleniumReusable(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}

	// ✅ Enter text safely
	public void EnterValue(WebElement element, String value) {
		wait.until(ExpectedConditions.visibilityOf(element));
		element.clear();
		element.sendKeys(value);
	}
	public void pageTitle() {
		String pageTitle=driver.getTitle();
		System.out.println("The title of the page is: " + pageTitle);
	}

	// ✅ Get text of element
	public void GetValue(WebElement element) {
		wait.until(ExpectedConditions.visibilityOf(element));
		System.out.println(element.getText());
	}

	// ✅ Print text of multiple elements
	public void MultipleGetText(List<WebElement> elements) {
		for (WebElement ele : elements) {
			wait.until(ExpectedConditions.visibilityOf(ele));
			System.out.println(ele.getText());
		}
	}

	// ✅ Safe Click with By locator (improved with retries & Actions)
	public void safeClick(By locator) {
		int retries = 3;
		for (int i = 0; i < retries; i++) {
			try {
				WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));

				// Scroll into view (center) + move mouse
				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
				new org.openqa.selenium.interactions.Actions(driver).moveToElement(element).perform();

				element.click();
				System.out.println("Clicked on: " + locator.toString());
				return;
			} catch (StaleElementReferenceException e) {
				System.out.println("StaleElementReferenceException on locator, retry " + (i + 1));
				pause(1);
			} catch (ElementClickInterceptedException e) {
				System.out.println("Click intercepted, retrying with JS click: " + locator.toString());
				WebElement element = driver.findElement(locator);
				((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
				return;
			} catch (TimeoutException e) {
				System.out.println("Element not clickable (timeout): " + locator.toString());
			} catch (Exception e) {
				System.out.println("Unexpected error while clicking locator: " + e.getMessage());
			}
		}
		System.out.println("❌ Failed to click after retries: " + locator.toString());
	}

	// ✅ Safe Click with WebElement (for PageFactory) with stronger handling
	public void safeClick(WebElement element) {
		int retries = 3;
		for (int i = 0; i < retries; i++) {
			try {
				wait.until(ExpectedConditions.elementToBeClickable(element));

				// Scroll into view (center) + move mouse
				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
				new org.openqa.selenium.interactions.Actions(driver).moveToElement(element).perform();

				element.click();
				System.out.println("Clicked on: " + element.toString());
				return;
			} catch (StaleElementReferenceException e) {
				System.out.println("StaleElementReferenceException on element, retry " + (i + 1));
				pause(1);
			} catch (ElementClickInterceptedException e) {
				System.out.println("Click intercepted, retrying with JS click: " + element.toString());
				((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
				return;
			} catch (TimeoutException e) {
				System.out.println("Element not clickable (timeout): " + element.toString());
			} catch (Exception e) {
				System.out.println("Unexpected error while clicking element: " + e.getMessage());
			}
		}
		System.out.println("❌ Failed to click after retries: " + element.toString());
	}

	// ✅ Pause execution
	public void pause(int seconds) {
		try {
			Thread.sleep(seconds * 1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

	}

	public void mouseHover(WebElement element) {
		act = new Actions(driver);
		act.moveToElement(element).build().perform();
	}

	public void moveElement(WebElement element) {
		act.moveToElement(element).click().build().perform();
	}

	public String screenshot(String path) {
		TakesScreenshot ts = (TakesScreenshot) driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File(path);

		try {
			dest.getParentFile().mkdirs(); // make sure folder exists
			FileUtils.copyFile(src, dest); // ✅ use copyFile, not copyDirectory
			System.out.println("Screenshot saved at: " + dest.getAbsolutePath());
			return dest.getAbsolutePath();
		} catch (Exception e) {
			System.out.println("Could not take screenshot: " + e.getMessage());
			return null;
		}
	}

	public void windowHandling() {
	    String parentWindow = driver.getWindowHandle();
	    Set<String> allWindowHandles = driver.getWindowHandles();

	    for (String handle : allWindowHandles) {
	        if (!handle.equals(parentWindow)) {
	            driver.switchTo().window(handle);
	            break;
	        }
	    }
	}
	public void attachScreenshotToExtentReport(Scenario scenario) {
	    if (driver != null) {
	        try {
	            // Capture screenshot as Base64
	            String base64Screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);

	            // ✅ Attach to Cucumber (optional, for JSON/pretty reports)
	            scenario.attach(((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES),
	                    "image/png", "FlipkartCucumberFramework");

	            // ✅ Attach to Extent report (Flipkart.html)
	            ExtentCucumberAdapter.addTestStepScreenCaptureFromPath(
	                    base64Screenshot, "Screenshot - " + scenario.getName());
	        } catch (Exception e) {
	            System.out.println("⚠️ Failed to attach screenshot: " + e.getMessage());
	        }
	    }
	}

	public void closeApp() {
		driver.quit();
		System.out.println("Browser Closed.");
	}
	
	public void navigateBack() {
		driver.navigate().back();
		}
}
