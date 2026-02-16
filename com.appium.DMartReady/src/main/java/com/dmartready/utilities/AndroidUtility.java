package com.dmartready.utilities;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.ScreenOrientation;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.appmanagement.ApplicationState;

public class AndroidUtility {
	AndroidDriver driver;

	public AndroidUtility(AndroidDriver driver) {
		this.driver = driver;
	}

	public void installApp(String path) {
		driver.installApp(path);
	}

	public void isAppInstalled(String appPackage) {
		boolean result = driver.isAppInstalled(appPackage);
		System.out.println(result);
	}

	public void activateApp(String appPackage) {
		driver.activateApp(appPackage);
	}

	public void closeApp(String appPackage) {
		driver.terminateApp(appPackage);
	}

	public void deleteApp(String appPackage) {
		driver.removeApp(appPackage);

	}

	public void ruInBackground(int time) {
		driver.runAppInBackground(Duration.ofSeconds(time));
	}

	public void appStatus(String appPackage) {
		ApplicationState status = driver.queryAppState(appPackage);
		System.out.println(status.toString());
	}
	
	public void currentActivity() {
		String acticity = driver.currentActivity();
		System.out.println(acticity);
	}
	
	public void keyboardEvent_BACK() {
		driver.pressKey(new KeyEvent(AndroidKey.BACK));
	}
	
	public void keyboardEvent_HOME() {
		driver.pressKey(new KeyEvent(AndroidKey.HOME));
	}
	
	
	public void openNotification()
	{
		driver.openNotifications();
	}
	
	public void keyboard() {
		driver.hideKeyboard();
	}
	
	public void data() {
		driver.toggleData();
	}
	
	public void wifi() {
		driver.toggleWifi();
	}
	public void airplaneMode() {
		driver.toggleAirplaneMode();
	}
	
	public void portraitOrientation() {
		ScreenOrientation screen = driver.getOrientation();
		driver.rotate(screen.PORTRAIT);
	}
	
	public void landscapeOrientation() {
		ScreenOrientation screen = driver.getOrientation();
		driver.rotate(screen.LANDSCAPE);
	}
	
	public void setClipboard(String text) {
		driver.setClipboardText(text);
	}
	
	public void getClipboard() {
		String text = driver.getClipboardText();
		System.out.println(text);
	}
	
	public void implicitWait(int time) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(time));
	}
	
	public String toast() {
		String msg=driver.findElement(AppiumBy.xpath("//android.widget.Toast[1]")).getText();
		System.out.println(msg);
		return msg;
	}
	
	public void searchAction() {
		driver.executeScript("mobile:performEditorAction", ImmutableMap.of("action","search"));
	}
	
	public void getContexts(String partialText) {
		Set<String> contexts = driver.getContextHandles();
		System.out.println(contexts.size());
		for(String ch:contexts)
		{
			System.out.println(ch);
			if(ch.contains(partialText)) {
			driver.context(ch);
			System.out.println(ch);
			break;
			}
		}
	}
 }


