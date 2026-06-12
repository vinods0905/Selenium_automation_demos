package base;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import io.appium.java_client.InteractsWithApps;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class Setup {
	protected AndroidDriver driver;// this is used to create appium driver interface reference

	@BeforeClass
	public void setUp() throws MalformedURLException {
		/*
		 * DesiredCapabilities cap=new DesiredCapabilities();
		 * cap.setCapability("platformName","Android");
		 * cap.setCapability("automationName","UiAutomator2");
		 * cap.setCapability("deviceName","vinodphone");
		 * //cap.setCapability("appium:udid","emulator-5554");
		 */

		// message in emulator
		/*
		 * options.setDeviceName("vinodphone");
		 * options.setAppPackage("com.google.android.apps.messaging");
		 * options.setAppActivity(
		 * "com.google.android.apps.messaging.ui.ConversationListActivity"); driver =
		 * new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
		 * driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		 */

		// options.setAppPackage("com.google.android.deskclock");
		// options.setAppActivity("com.android.deskclock.DeskClock");
		// if you want to use your own application delete above two codes and run the
		// options.setApp
		// set app
		// options.setApp(new File("src/test/resources/DeskClock.apk"));
		// set platform
		UiAutomator2Options options = new UiAutomator2Options();
		options.setDeviceName("Vinodphone");
		options.setPlatformName("Android");
		options.setApp(
				"D://vinod_s//Courses//Automation_testing_starAgile//webdriver//Vinod_subramanian_SeleniumDemos//AppiumDemos//src//test//resources//apks//ApiDemos-debug.apk");
		driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	}

	@AfterClass
	public void tearDown() {

		((InteractsWithApps) driver).removeApp("");
		driver.quit();

	}
}
