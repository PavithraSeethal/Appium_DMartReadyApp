package com.dmartready.objectrepository;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class MyAccountPage {
AndroidDriver driver;
	
	public MyAccountPage(AndroidDriver driver) {
		this.driver=driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}
	
	
   @AndroidFindBy(id="in.dmart:id/tvActionBtnText")
   private WebElement loginButton;
   
   public WebElement getLoginButton() {
	   return loginButton;
   }
   
   
   
}
