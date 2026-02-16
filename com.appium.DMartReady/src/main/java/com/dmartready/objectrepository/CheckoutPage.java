package com.dmartready.objectrepository;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class CheckoutPage {
	AndroidDriver driver;

	public CheckoutPage(AndroidDriver driver) {
		this.driver = driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}
	
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Home Delivery']")
	private WebElement homeDeliveryLink;
	@AndroidFindBy(id = "in.dmart:id/tvPickUpLocationEmptyTextField")
	private WebElement tapToSelectButton;
	@AndroidFindBy(xpath = "in.dmart:id/tvConfirmAddressBtn")
	private WebElement confirmAddressButton;
	@AndroidFindBy(id = "in.dmart:id/llAddNewAddress")
	private WebElement addNewAddress;
	

	public WebElement getHomeDeliveryLink() {
		return homeDeliveryLink;
	}

	public WebElement getTapToSelectButton() {
		return tapToSelectButton;
	}
	
	public WebElement getConfirmAddressButton() {
		return confirmAddressButton;
	}
	public WebElement getAddNewAddress() {
		return addNewAddress;
	}
	
	

	
	
	
	
}
