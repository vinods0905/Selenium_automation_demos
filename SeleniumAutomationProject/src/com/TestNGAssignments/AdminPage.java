package com.TestNGAssignments;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class AdminPage {

	WebDriver driver;

	private By leftMenuOptions = By.xpath("//ul[@class=\"oxd-main-menu\"]/li/a");

	private By searchUserNameField = By
			.xpath("//div[@class=\"oxd-input-group oxd-input-field-bottom-space\"]/div[2]/input");
	private By searchRoleDropdown = By.xpath(
			"/html[1]/body[1]/div[1]/div[1]/div[2]/div[2]/div[1]/div[1]/div[2]/form[1]/div[1]/div[1]/div[2]/div[1]/div[2]/div[1]/div[1]/div[1]");

	private By searchStatusDropdown = By.xpath(
			"//div[@class='oxd-select-text oxd-select-text--focus']//div[@class='oxd-select-text-input'][normalize-space()='-- Select --']");
	private By searchButton = By.xpath("//button[@type=\"submit\"]");

	public AdminPage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver = driver;
	}

	public int getLeftMenuOptionsCount() {
		List<WebElement> options = driver.findElements(leftMenuOptions);
		return options.size();
	}

	public void searchByUserName(String username) {
		driver.findElement(searchUserNameField).sendKeys(username);
		driver.findElement(searchButton).click();
		// Display total records found (assumed implementation)
		System.out.println("Total records found for username: " + username);
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		displayTotalRecordsFound();
		refreshPage();
	}

	private void displayTotalRecordsFound() {

		List<WebElement> rows = driver
				.findElements(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[2]/div[3]/div/div[2]"));
		System.out.println("Total records found: " + rows.size());
	}

	public void searchByUserRole(String role) {
		Select roleSelect = new Select(driver.findElement(searchRoleDropdown));

		roleSelect.selectByVisibleText(role);
		driver.findElement(searchButton).click();
		try {
			Thread.sleep(2000); // Sleep for 2 seconds (not recommended for production code)
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		displayTotalRecordsFound();
		System.out.println("Total records found for role: " + role);
		refreshPage();

	}

	public void searchByUserStatus(String status) {
		Select statusSelect = new Select(driver.findElement(searchStatusDropdown));
		statusSelect.selectByVisibleText(status);
		driver.findElement(searchButton).click();
		displayTotalRecordsFound();
		System.out.println("Total records found for status: " + status);
		refreshPage();

	}

	private void refreshPage() {
		driver.navigate().refresh();
	}

}
