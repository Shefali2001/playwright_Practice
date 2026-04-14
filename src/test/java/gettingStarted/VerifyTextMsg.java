package gettingStarted;

import org.testng.Assert;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class VerifyTextMsg {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Browser browser = Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));
		Page page = browser.newPage();
		page.navigate("https://freelance-learn-automation.vercel.app/login");
		
		page.locator(".submit-btn").click();
		String expected = "Email and Password is required";
//		String actual = page.locator(".errorMessage").textContent();  //Returns all text inside the element
//		System.out.println("actual msg : "+actual);
		
//		String actual = page.locator(".errorMessage").innerText();  //Returns only the text visible to the user
//		System.out.println("actual msg : "+actual);
		
		String msgviaJS = (String)page.evaluate("document.getElementsByClassName('errorMessage')[0].textContent");
		System.out.println("actual msg : "+msgviaJS);
		
		Assert.assertEquals(msgviaJS, expected);
		boolean assertionResult = msgviaJS.equals(expected);
		System.out.println("assertion Result is " +assertionResult);
		
		Assert.assertTrue(msgviaJS.contains("is required"));
		
	}

}
