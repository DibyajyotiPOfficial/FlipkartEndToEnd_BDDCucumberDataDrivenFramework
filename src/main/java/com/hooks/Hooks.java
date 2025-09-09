package com.hooks;

import java.io.IOException;

import com.BaseClass.Library;
import com.ReusableFunctions.SeleniumReusable;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks extends Library {
	
	SeleniumReusable sr;

	public static Scenario scenario;

	@Before
	public void test(Scenario Cucumberscenario) {

		scenario = Cucumberscenario;
		launchApplication();

	}
	@After
	public void cleanUp(Scenario scenario) throws IOException {
		sr = new SeleniumReusable(driver);
		sr.attachScreenshotToExtentReport(scenario);
		sr.closeApp();
	}
}
