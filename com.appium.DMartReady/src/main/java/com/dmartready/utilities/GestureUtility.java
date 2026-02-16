package com.dmartready.utilities;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;

public class GestureUtility {

	AndroidDriver driver;

	public GestureUtility(AndroidDriver driver) {
		this.driver = driver;
	}

	public void clickByElements(WebElement ele) {
		((JavascriptExecutor) driver).executeScript("mobile:clickGesture",
				ImmutableMap.of("elementId", ((RemoteWebElement) ele).getId()));
	}

	public void clickByCoordinates(int x, int y) {
		((JavascriptExecutor) driver).executeScript("mobile:clickGesture", ImmutableMap.of("x", x, "y", y));
	}

	public void doubleClickByElements(WebElement ele) {
		((JavascriptExecutor) driver).executeScript("mobile:doubleClickGesture",
				ImmutableMap.of("elementId", ((RemoteWebElement) ele).getId()));
	}

	public void doubleClickByCoordinates(int x, int y) {
		((JavascriptExecutor) driver).executeScript("mobile:doubleClickGesture", ImmutableMap.of("x", x, "y", y));
	}

	public void longClickByElements(WebElement ele, int time) {
		((JavascriptExecutor) driver).executeScript("mobile:longClickGesture",
				ImmutableMap.of("elementId", ((RemoteWebElement) ele).getId(), "duration", time));
	}

	public void longtClickByCoordinates(int x, int y, int time) {
		((JavascriptExecutor) driver).executeScript("mobile:longClickGesture",
				ImmutableMap.of("x", x, "y", y, "duration", time));
	}

	public void dragAndDrop(WebElement ele, int x, int y) {
		((JavascriptExecutor) driver).executeScript("mobile:dragGesture",
				ImmutableMap.of("elementId", ((RemoteWebElement) ele).getId(), "endX", x, "endY", y));
	}

	public void zoomIn(WebElement ele, double percent) {
		((JavascriptExecutor) driver).executeScript("mobile:pinchOpenGesture",
				ImmutableMap.of("elementId", ((RemoteWebElement) ele).getId(), "percent", percent));
	}

	public void zoomOut(WebElement ele, double percent) {
		((JavascriptExecutor) driver).executeScript("mobile:pinchCloseGesture",
				ImmutableMap.of("elementId", ((RemoteWebElement) ele).getId(), "percent", percent));
	}

	public void swipeByCoordinates(int left, int width, int top, int height, String direction, double percent) {
		((JavascriptExecutor) driver).executeScript("mobile:swipeGesture", ImmutableMap.of("left", left, "width", width,
				"top", top, "height", height, "direction", direction, "percent", percent));
	}

	public void swipeByElement(WebElement ele, double percent, String direction) {
		((JavascriptExecutor) driver).executeScript("mobile:swipeGesture", ImmutableMap.of("elementId",
				((RemoteWebElement) ele).getId(), "direction", direction, "percent", percent));
	}

	public WebElement scrollByText(String text) {
		WebElement txt = driver.findElement(AppiumBy
				.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"" + text + "\"));"));
		return txt;
	}

	public WebElement scrollByXpath(String xpath) {
		WebElement txt = driver.findElement(AppiumBy
				.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"" + xpath + "\"));"));
		return txt;

	}
	
	
	
	public WebElement scrollByTextContains(String text) {
		WebElement txt = driver.findElement(AppiumBy
				.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().textContains(\""+text+"\"))"));
		return txt;
	}

}
