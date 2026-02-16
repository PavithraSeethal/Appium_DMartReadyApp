package com.dmartready.objectrepository;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class CartPage {
	AndroidDriver driver;

	public CartPage(AndroidDriver driver) {
		this.driver = driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}
	
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Your minimum order value should be ₹ 500.']")
	private WebElement alertMessage;
	@AndroidFindBy(id = "in.dmart:id/rlCartWidgetPlus")
	private WebElement plusIcon;
	@AndroidFindBy(id = "in.dmart:id/btnProceedToCheckout")
	private WebElement checkoutButton;

	public WebElement getAlertMessage() {
		return alertMessage;
	}
	
	public WebElement getPlusIcon() {
		return plusIcon;
	}
	
	public WebElement getcheckoutButton() {
		return checkoutButton;
	}
	
	
	
	
	
}
