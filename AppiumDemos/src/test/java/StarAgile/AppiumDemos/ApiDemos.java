package StarAgile.AppiumDemos;

import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.annotations.Test;

import com.google.common.collect.ImmutableMap;

import base.Setup;
import io.appium.java_client.AppiumBy;

public class ApiDemos extends Setup {

	@Test
	public void launchApp() {
		System.out.println("app installed successfullys");

	}

	@Test(description = "drag and drop")

	public void draganddrop() {
		driver.findElement(AppiumBy.accessibilityId("Views")).click();
		driver.findElement(AppiumBy.accessibilityId("Drag and Drop")).click();
		WebElement source = driver.findElement(AppiumBy.id("io.appium.android.apis:id/drag_dot_1"));

		((JavascriptExecutor) driver).executeScript("mobile:dragGesture",
				ImmutableMap.of("elementId", ((RemoteWebElement) source).getId(), "endX", 647, "endY", 580));

	}

	@Test(description = "Long Press")
	public void longPress() {

		driver.findElement(AppiumBy.accessibilityId("Views")).click();
		driver.findElement(AppiumBy.accessibilityId("Expandable Lists")).click();
		driver.findElement(AppiumBy.accessibilityId("1. Custom Adapter")).click();

		WebElement ele = driver.findElement(By.xpath("//android.widget.TextView[@text=\"People Names\"]"));
		longpressAction(ele);

	}

	private void longpressAction(WebElement ele) {
		// TODO Auto-generated method stub

		((JavascriptExecutor) driver).executeScript("mobile: longClickGesture",
				ImmutableMap.of("elementId", ((RemoteWebElement) ele).getId(), "duration", 2000));

	}

	@Test(description = "scroll")
	public void scroll() throws InterruptedException {
		driver.findElement(AppiumBy.accessibilityId("Views")).click();
		// where to scroll is known prior

		// uiscrollable is a class for which we are creating object from that we are
		// creating a method scrollintoview by using the text parameter

		Thread.sleep(2000);
		driver.findElement(AppiumBy.androidUIAutomator(
				"new UiScrollable(new UiSelector().scrollable(true).instance(0)).scrollIntoView(new UiSelector().text(\"WebView\").instance(0))"));

		driver.findElement(By.xpath("//android.widget.TextView[@content-desc=\"WebView\"]")).click();
		Thread.sleep(5000);
		driver.navigate().back();
		driver.findElement(AppiumBy.androidUIAutomator(
				"new UiScrollable(new UiSelector().scrollable(true).instance(0)).scrollIntoView(new UiSelector().text(\"Buttons\").instance(0))"));

		driver.findElement(By.xpath("//android.widget.TextView[@content-desc=\"Buttons\"]")).click();

	}

	@Test(description = "swipe")
	public void swipe() {
		driver.findElement(AppiumBy.accessibilityId("Views")).click();
		/*
		 * driver.findElement( AppiumBy.
		 * androidUIAutomator("new uiScrollable(new uiSelector().scrollIntoView(text(\"WebView\"));"
		 * )) .click();
		 */
		// swipe
		/*
		 * ((JavascriptExecutor) driver).executeScript("mobile: swipeGesture",
		 * ImmutableMap.of("elementId", ((RemoteWebElement)
		 * driver.findElement(By.id("android:id/title"))).getId(), "direction", "left",
		 * "percent", 0.75));
		 */
		((JavascriptExecutor) driver).executeScript("mobile: scroll",
				ImmutableMap.of("direction", "left", "percent", 0.75));

	}

	@Test(description = "screenshot")
	public void screenshot() {
		WebElement element = driver.findElement(AppiumBy.accessibilityId("Access'ibility"));
		boolean isDisplayed = element.isDisplayed();
		if (!isDisplayed) {
			capstureScreenshot();
		}
	}

	private void capstureScreenshot() {
		// TODO Auto-generated method stub
		// Date today=new Date();
		File screenFile = driver.getScreenshotAs(OutputType.FILE);
		File saveFile = new File("/AppiumDemos/src/test/resources/screenshots/screenshot" + "_" + ".png");

	}
}
