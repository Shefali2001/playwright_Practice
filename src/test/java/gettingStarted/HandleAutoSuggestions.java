package gettingStarted;


import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class HandleAutoSuggestions {

	public static void main(String[] args) {
		Browser browser = Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));
		Page page = browser.newPage();
		page.navigate("https://www.google.com/");
		
		page.locator("xpath = //textarea[@class='gLFyf']").fill("mukesh otwani ");
		Locator locator =page.locator("xpath=//ul[@role='listbox']//li");
		System.out.println("total count : " + locator.count());
		
//		for(int i=0;i<=locator.count();i++)
//		{
//			String value = locator.nth(i).innerText();
//			System.out.println(value);
//			
//			if(value.contains("playwright"))
//			{
//				locator.nth(i).click();
//				break;
//			}
//				
//					
//		}
		
		//>>>>>>>>>>>>> if u want to click on specific value <<<<<<<<<<<<<<
		locator.nth(3).click();
		
	
	}
}
