package com.dmartready.utilities;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.dmartready.objectrepository.AddAddressPage;
import com.dmartready.objectrepository.CartPage;
import com.dmartready.objectrepository.CheckoutPage;
import com.dmartready.objectrepository.EnterCompleteAddressDetailsPage;
import com.dmartready.objectrepository.HomePage;
import com.dmartready.objectrepository.LoginPage;
import com.dmartready.objectrepository.MyAccountPage;
import com.dmartready.objectrepository.ProductDetailPage;
import com.dmartready.objectrepository.ProductPage;
import com.dmartready.objectrepository.ShopByCategoryPage;
import com.dmartready.objectrepository.WelcomePage;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class BaseClass {
	public AppiumDriverLocalService service;
	public AndroidDriver driver;
	
	public FileUtility fUtil = new FileUtility();
	public ExcelUtility eUtil=new ExcelUtility();
	public AndroidUtility aUtil;
	public GestureUtility gUtil ;
	
	public WelcomePage wp; 
	public MyAccountPage ap; 
	public HomePage hp; 
	public ProductDetailPage pdp; 
	public ShopByCategoryPage scp;
	public ProductPage pp;
	public CartPage cp;
	public CheckoutPage cop;
	public AddAddressPage aap;
	public EnterCompleteAddressDetailsPage ead;
	public LoginPage lp;

	@BeforeSuite
	public void startServer() {
		File f = new File("C:\\Users\\Admin\\AppData\\Roaming\\npm\\node_modules\\appium\\build\\lib\\main.js");
		service = new AppiumServiceBuilder().withAppiumJS(f)
				                            .withIPAddress("127.0.0.1").usingPort(4723)
				                            .withTimeout(Duration.ofSeconds(300)).build();

		service.start();
	}

	@BeforeClass
	public void launchApp() throws IOException {
		// UiAutomator2Options op=new UiAutomator2Options();
		DesiredCapabilities dc = new DesiredCapabilities();
		dc.setCapability("platformName", fUtil.readDataFromPropertiesFile("platformName"));
		dc.setCapability("automationName", fUtil.readDataFromPropertiesFile("automationName"));
		dc.setCapability("deviceName", fUtil.readDataFromPropertiesFile("deviceName"));
		dc.setCapability("udid", fUtil.readDataFromPropertiesFile("udid"));

		dc.setCapability("appPackage", fUtil.readDataFromPropertiesFile("appPackage"));
		dc.setCapability("appActivity", fUtil.readDataFromPropertiesFile("appActivity"));

		URL u = new URL(fUtil.readDataFromPropertiesFile("url"));
		driver = new AndroidDriver(u, dc);
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
	}

	@BeforeMethod
	public void login() {
		
		aUtil = new AndroidUtility(driver);
		gUtil = new GestureUtility(driver);
		
		wp = new WelcomePage(driver);
		ap = new MyAccountPage(driver);
	    hp = new HomePage(driver);
		pdp = new ProductDetailPage(driver);
	    scp = new ShopByCategoryPage(driver);
		pp = new ProductPage(driver);
		cp=new CartPage(driver);
		cop=new CheckoutPage(driver);
		aap=new AddAddressPage(driver);
		ead=new EnterCompleteAddressDetailsPage(driver);
		lp=new LoginPage(driver);
      
	}

	@AfterMethod
	public void logout() {
	}

	@AfterClass
	public void closeApp() throws IOException {
		driver.terminateApp(fUtil.readDataFromPropertiesFile("appPackage"));
	}

	@AfterSuite
	public void stopTheServer() {
		service.stop();
	}
}
