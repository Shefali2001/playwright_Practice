package gettingStarted;

import java.util.List;
import java.util.regex.Pattern;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Frame;
import com.microsoft.playwright.FrameLocator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class Iframe {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Browser browser = Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));
		Page page = browser.newPage();
		page.navigate("https://www.redbus.in/");
		
		page.locator("xpath=//button[normalize-space()='Account']").click();
		page.locator("xpath=//button[@aria-label='Log in']").click();
		page.locator("xpath=//input[@type='tel']").fill("1234567890");

		
//		List<Frame> allframes = page.frames();
//		System.out.println("Total numbers of frame :"+ allframes.size());
//		
//		FrameLocator frame = page.frameLocator("//iframe[@class='modalIframe']");
//		frame.locator("xpath=//input[@type='tel']").fill("1234567890");
		
		Frame frame = page.frameByUrl(Pattern.compile(".*login.*"));

	}
}
