package com.appium.DMartReady;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.dmartready.objectrepository.HomePage;
import com.dmartready.objectrepository.MyAccountPage;
import com.dmartready.objectrepository.ProductDetailPage;
import com.dmartready.objectrepository.ProductPage;
import com.dmartready.objectrepository.ShopByCategoryPage;
import com.dmartready.objectrepository.WelcomePage;
import com.dmartready.utilities.AndroidUtility;
import com.dmartready.utilities.BaseClass;
import com.dmartready.utilities.GestureUtility;

import io.appium.java_client.AppiumBy;

public class AddProductToCartAndVerify extends BaseClass {
	@Test
	public void addProductTocartAndVerify() throws InterruptedException {
		
		wp.getContinueButton().click();
		wp.getOptions().click();
		wp.getConfirmButton().click();
		Thread.sleep(3000);
		gUtil.clickByCoordinates(300, 450);
		hp.getCategoryIcon().click();

		gUtil.scrollByTextContains("Electronics & Appliances").click();

		scp.getSubCategory().click();

		pp.getProductName().click();

		Thread.sleep(2000);
		pdp.getProductImage1().click();
		WebElement img1= pdp.getswipeImageList();
		gUtil.swipeByElement(img1, .75, "left");
		pdp.getSmallProductImage().click();
		WebElement img2 = pdp.getProductImage2();
		gUtil.doubleClickByElements(img2);
		Thread.sleep(2000);
		gUtil.zoomOut(img2, 0.75);
		Thread.sleep(2000);
		aUtil.keyboardEvent_BACK();
		pdp.getAddToCartButton().click();
		pdp.getCartIcon().click();
		
//		String alertMessage = cp.getAlertMessage().getText();		
		String alertMessage = driver.findElement(AppiumBy.xpath("//android.widget.TextView[@text='Your minimum order value should be ₹ 500.']")).getText();
		System.out.println(alertMessage);
		
		Thread.sleep(3000);
		String actualProductName = driver.findElement(AppiumBy.xpath("//android.widget.TextView[@text='Hapipola Energy Power Bank - Black (10000 Mah) : 1 Unit']")).getText();
		Assert.assertEquals(actualProductName, "Hapipola Energy Power Bank - Black (10000 Mah) : 1 Unit");
		System.out.println("Product is added to cart successfully");
				
		cp.getPlusIcon().click();
		cp.getcheckoutButton().click();
		lp.getPhoneNumber().click();
		lp.getContinueButton().click();
		Thread.sleep(3000);
		aUtil.toast();
		cp.getcheckoutButton().click();
		
		
		cop.getHomeDeliveryLink().click();
		Thread.sleep(3000);
		cop.getTapToSelectButton().click();
		cop.getAddNewAddress().click();
		
		aap.getAddressSearchTF().sendKeys("Gopalan workspace");
		gUtil.scrollByTextContains("Gopalan Workspace- Banashankari, 3rd Phase").click();
		aap.getEnterAddressdetailsButton().click();
	
		ead.getHouseNumberTF().sendKeys("Tekpyramid");
		ead.getConfirmAddress().click();			
	}

		
	}

