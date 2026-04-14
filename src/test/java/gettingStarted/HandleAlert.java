package gettingStarted;

import org.testng.Assert;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class HandleAlert {

	public static void main(String[] args) {
		try {
			Browser browser = Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));
			Page page = browser.newPage();
			page.navigate("https://the-internet.herokuapp.com/javascript_alerts");
			
			page.onceDialog(dialog -> {
				String msg = dialog.message();
				System.out.println("Dialog text is "+ msg);
				Assert.assertTrue(msg.contains("I am a JS Alert"));
				dialog.accept();
				
			
			});
			page.locator("xpath=//button[text()='Click for JS Alert']").click();
			
			page.onceDialog(dialog -> {
				String msg = dialog.message();
				System.out.println("Dialog text is "+ msg);
				Assert.assertTrue(msg.contains("I am a JS Confirm"));
				dialog.dismiss();				
			
			});
			page.locator("xpath=//button[text()='Click for JS Confirm']").click();
			
			page.onceDialog(dialog ->{
				String msg = dialog.message();
				System.out.println("Dialog text is " + msg);
				Assert.assertTrue(msg.contains("I am a JS prompt"));
				dialog.accept("shinchu sutzu");
			});
			page.locator("xpath=//button[text()='Click for JS Prompt']").click();
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
}
}
