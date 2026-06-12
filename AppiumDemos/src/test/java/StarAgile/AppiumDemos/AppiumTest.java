package StarAgile.AppiumDemos;

import org.testng.annotations.Test;

import base.Setup;
import io.appium.java_client.AppiumBy;
import pages.Messages;

public class AppiumTest extends Setup {

	@Test
	public void sampleTest() {
		System.out.println(driver.getSessionId());
		driver.findElement(AppiumBy.id("com.google.android.deskclock:id/fab")).click();
		/*
		 * driver.findElement(AppiumBy.id(
		 * "com.google.android.deskclock:id/open_search_view_edit_text"))
		 * .sendKeys("Bagnalore");
		 */
		driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().text(\"Bangalore, Karnataka, India\")"))
				.click();

		Messages messages = new Messages(driver);
		messages.setSearchBox("Bangalore");

	}

}
