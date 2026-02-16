package com.dmartready.objectrepository;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class HomePage {
	AndroidDriver driver;

	public HomePage(AndroidDriver driver) {
		this.driver = driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}
	
	
    @AndroidFindBy(id="in.dmart:id/ivMenuCategory")
    private WebElement categoryIcon;    
    @AndroidFindBy(id = "in.dmart:id/ivMenuMyAccount")
	private WebElement myAccountIcon;
    
    public WebElement getCategoryIcon() {
		return categoryIcon;
	}
    public WebElement getMyAccountIcon() {
		return myAccountIcon;
	}

    
	}


