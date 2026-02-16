package com.dmartready.objectrepository;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class ProductDetailPage {
	AndroidDriver driver;

	public ProductDetailPage(AndroidDriver driver) {
		this.driver = driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}

	@AndroidFindBy(xpath= "//android.widget.ImageView[@resource-id=\"in.dmart:id/img_activity_pdp_productimage\"]")
	private WebElement productImage1;
	@AndroidFindBy(xpath = "(//android.widget.ImageView[@resource-id=\"in.dmart:id/img_pdp_thumbnail\"])[1]")
	private WebElement swipeImageList;
	@AndroidFindBy(xpath = "(//android.widget.ImageView[@resource-id=\"in.dmart:id/img_pdp_thumbnail\"])[4]")
	private WebElement smallProductImage;
	@AndroidFindBy(xpath = "//android.widget.ImageView[@resource-id=\"in.dmart:id/img_activity_pdp_Zoom_productimage\"]")
	private WebElement productimage2;
	@AndroidFindBy(id = "in.dmart:id/pdButtonWidgetAddToCartBtn")
	private WebElement addToCartButton;
	@AndroidFindBy(id = "in.dmart:id/ic_cart_icon")
	private WebElement cartIcon;

	public WebElement getProductImage1() {
		return productImage1;
	}

	public WebElement getswipeImageList() {
		return swipeImageList;

	}
	public WebElement getSmallProductImage() {
		return smallProductImage;

	}
	public WebElement getProductImage2() {
		return productimage2;

	}
	public WebElement getAddToCartButton() {
		return addToCartButton;

	}
	
	
	public WebElement getCartIcon() {
		return cartIcon;

	}
}
