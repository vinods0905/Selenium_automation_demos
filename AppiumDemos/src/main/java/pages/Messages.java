package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidBy;

public class Messages {
	private AppiumDriver driver;

	// what is page factory?
	// page factory is a design pattern that is used to create object repository of
	// webelements
	// intialize the webelement

	public Messages(AppiumDriver driver) {
		PageFactory.initElements(driver, this);
		this.driver = driver;

	}

	@AndroidBy(id = "com.google.android.deskclock:id/open_search_view_edit_text")
	private WebElement searchbox;

	public void setSearchBox(String text) {
		searchbox.sendKeys(text);
	}

}
