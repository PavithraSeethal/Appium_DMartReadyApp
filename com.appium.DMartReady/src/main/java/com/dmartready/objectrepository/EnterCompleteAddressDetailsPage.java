package com.dmartready.objectrepository;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class EnterCompleteAddressDetailsPage {
	AndroidDriver driver;

	public EnterCompleteAddressDetailsPage(AndroidDriver driver) {
		this.driver = driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}
	
	@AndroidFindBy(id = "in.dmart:id/etApartmentDetails")
	private WebElement houseNumberTF;
	@AndroidFindBy(id = "in.dmart:id/btnProceed")
	private WebElement confirmAddress;
	
	public WebElement getHouseNumberTF() {
		return houseNumberTF;
	}
	public WebElement getConfirmAddress() {
		return confirmAddress;
	}

}
