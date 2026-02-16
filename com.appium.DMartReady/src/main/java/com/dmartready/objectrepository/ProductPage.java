package com.dmartready.objectrepository;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class ProductPage {
	AndroidDriver driver;

	public ProductPage(AndroidDriver driver) {
		this.driver = driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}
	
	
    @AndroidFindBy(xpath="//android.widget.TextView[@resource-id=\"in.dmart:id/txt_listitem_plp_title\" and @text=\"Hapipola Energy Power Bank - Black (10000 Mah) : 1 Unit\"]")
    private WebElement productName;  
    
    public WebElement getProductName() {
    	
		return productName;
		
	}
}
