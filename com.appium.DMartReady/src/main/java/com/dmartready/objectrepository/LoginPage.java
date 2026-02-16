package com.dmartready.objectrepository;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class LoginPage {
	AndroidDriver driver;

	public LoginPage(AndroidDriver driver) {
		this.driver = driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}
	
    @AndroidFindBy(xpath="//android.widget.LinearLayout[@content-desc=\"095359 06151\"]/android.widget.LinearLayout")
    private WebElement phoneNumber;    
    @AndroidFindBy(id="in.dmart:id/btnLoginInUser")
    private WebElement continueButton; 
    
    public WebElement getPhoneNumber() {
		return phoneNumber;
	}  
    public WebElement getContinueButton() {
		return continueButton;
	}
}
