package com.dmartready.objectrepository;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class AddAddressPage {
	AndroidDriver driver;

	public AddAddressPage(AndroidDriver driver) {
		this.driver = driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}
	
	@AndroidFindBy(id = "in.dmart:id/etAddressDetails")
	private WebElement addressSearchTF;
	@AndroidFindBy(id = "in.dmart:id/tvEnterAddressBtn")
	private WebElement enterAddressdetailsButton;
	
	public WebElement getAddressSearchTF() {
		return addressSearchTF;
	}
	
	public WebElement getEnterAddressdetailsButton() {
		return enterAddressdetailsButton;
	}
	
	
}
