package com.TestNGDemos;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
//page object model
//D11POM_Client and rdifflogin are connected

public class RediffLogin {
	// page factoring

	// please locate a contorl whose xpath is
	// "//input[@id='login1']" and store it in the control
	// user name
	// please locate a contral whose name is proceed and store it in the control
	// signInBtn
	// we have to read this control immediately after creating the class
	// 2nd assignment use this method
	// page factory those controls that we are using in our script we are trying to
	// read all those controls at once eg:@FindBy(xpath = "//input[@id='login1']")
	// and store it in the WebElement userName;
	// pagefactory is used to store the controls

	WebDriver driver;
	@FindBy(xpath = "//input[@id='login1']")
	WebElement userName;// initializing
	@FindBy(name = "proceed")
	WebElement signInBtn;// intializing

	// the below constructor was created by right click-> soruce->generate
	// consturctor using fields

	public RediffLogin(WebDriver driver) {

		this.driver = driver;
		// we have to read the above control which is in @FIndBy immediately creating
		// the class
		PageFactory.initElements(driver, this);// initialise the two objects userName and signInBtn
	}

	public void opensite() {
		driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
	}

	public void setUserName(String un) {
		// driver.findElement(By.xpath("//input[@id='login1']")).sendKeys(un);
		userName.clear();
		userName.sendKeys(un);
	}

	public void clickOnSignInBtn() {
		// driver.findElement(By.name("proceed")).click();
		signInBtn.click();
	}

	public void hadleAlert() throws InterruptedException {
		// creating an object of type Alert
		Alert alt = driver.switchTo().alert();
		System.out.println(alt.getText());
		Thread.sleep(2000);
		alt.accept();
	}

	public void tearDown() {
		driver.close();
	}
}
