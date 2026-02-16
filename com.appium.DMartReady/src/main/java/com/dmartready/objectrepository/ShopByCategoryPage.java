package com.dmartready.objectrepository;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class ShopByCategoryPage {
	AndroidDriver driver;

	public ShopByCategoryPage(AndroidDriver driver) {
		this.driver = driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}
	
	
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Computer & Mobile Accessories']")
    private WebElement clickSubCategory;  
    
    public WebElement getSubCategory() {
		return clickSubCategory;
	}
    
    
}
