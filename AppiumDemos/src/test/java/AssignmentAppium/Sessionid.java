package AssignmentAppium;

import org.testng.annotations.Test;

import base.Setup;

public class Sessionid extends Setup {

	@Test(description = "session id")
	public void sessionid() {
		System.out.println("session id is" + driver.getSessionId());

	}

	@Test(description = "launch app")
	public void launchapp() {
		System.out.println("app installed successfullys");
	}
}
