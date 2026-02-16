package com.dmartready.objectrepository;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class WelcomePage {
	AndroidDriver driver;

	public WelcomePage(AndroidDriver driver) {
		this.driver = driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}

	
	@AndroidFindBy(id = "in.dmart:id/etPinCodeSearch")
	private WebElement delivaryLocationTextField;
	@AndroidFindBy(xpath ="//android.widget.TextView[@resource-id=\"in.dmart:id/tvGpsEnableButton\"]")
	private WebElement continueButton;
	@AndroidFindBy(xpath ="//android.widget.Button[@resource-id=\"com.android.permissioncontroller:id/permission_allow_one_time_button\"]")
	private WebElement options;
	@AndroidFindBy(id ="in.dmart:id/btnConfirmLocation")
	private WebElement confirmButton;
	

	

	public WebElement getLocationField() {
		return delivaryLocationTextField;
	}
	public WebElement getContinueButton() {
		return continueButton;
	}
	public WebElement getOptions() {
		return options;
	}
	public WebElement getConfirmButton() {
		return confirmButton;
	}

}
