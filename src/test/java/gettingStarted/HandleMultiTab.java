package gettingStarted;

import java.util.List;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class HandleMultiTab {

	public static void main(String[] args) {
		
		//for single tab
//		Browser browser = Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));
//		BrowserContext context = browser.newContext(); // Create a new incognito browser context
//		
//		Page page = context.newPage(); // Create a new page inside context.
//		
//		page.navigate("https://freelance-learn-automation.vercel.app/login");
//		
//		Page newPage = context.waitForPage(()->     //Performs action and waits for a new Page to be created in the context.
//		{
//			page.locator("//a[@href='https://youtube.com/MukeshOtwani']").first().click();
//		});
//		newPage.locator("xpath=//input[@name='search_query']").last().fill("playwright java");
//		page.bringToFront();
//		newPage.bringToFront();
		
		//for multi tab
		
		Browser browser = Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));
		BrowserContext context = browser.newContext();
		
		Page page = context.newPage();
		page.navigate("https://freelance-learn-automation.vercel.app/login");
		
		Locator allLinks = page.locator("xpath=//div[@class='social']//a");
		
		for(int i=0;i<allLinks.count();i++)
		{
			allLinks.nth(i).click();
		}
		
		List<Page> allpages = context.pages();
		
		for(Page p:allpages)
		{
			String title = p.title();
			if(title.contains("Facebook"))
			{
				p.bringToFront();
				p.locator("xpath=//input[@name='email']").last().fill("shefprajapati@gmail.com");
				break;
			}
		}
		
		page.bringToFront();
			
		
	}

}
