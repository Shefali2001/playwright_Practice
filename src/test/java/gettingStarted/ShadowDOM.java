package gettingStarted;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class ShadowDOM {
	public static void main(String[] args) {
		
		Browser browser = Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));
		
		Page page = browser.newPage();
		page.navigate("https://selectorshub.com/xpath-practice-page/");
		
		// make sure shadow root is open - if close then not allowed
		Locator shadowRoot = page.locator("div#userName");
		
		shadowRoot.locator("#kils").fill("shefali");
		
		//direct- 2nd way
		page.locator("#username #kils").fill("shefali");
		
		
	}
}
