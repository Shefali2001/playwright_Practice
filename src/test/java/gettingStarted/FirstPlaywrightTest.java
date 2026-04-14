package gettingStarted;

import java.util.regex.Pattern;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.assertions.PlaywrightAssertions;

public class FirstPlaywrightTest {
	public static void main(String[] args)
	{
		Page page = null;
		Browser browser = null;
		
		try {
		
			browser = Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));
			page = browser.newPage();
			page.navigate("https://www.kinitro.work/");
			
			String title = page.title();
			System.out.println("Title is "+ title);
			PlaywrightAssertions.assertThat(page).hasTitle(Pattern.compile("omnidya_dashcam_services"));
			
			//------------------ LOCATOR----------------
			
//			page.locator("#email1").fill("abc1@gmail.com");
//			page.locator("#password1").click();
//			page.locator("#password1").fill("Abc@123");
//			page.locator(".submit-btn").click();
			
			//-----------------PLACEHOLDER--------------
			
			page.getByPlaceholder("Email").fill("janvi_qa@mailinator.com");
			page.getByPlaceholder("Password").fill("Mars@2424");
			
			//-----------------USING XPATH -------------
			
//			page.locator("xpath=//input[@name='email1']").fill("admin@gmail.com"); /* or page.locator("xpath=//input[@type='email']"); */ 
//			page.locator("xpath=//input[@name='password1']").fill("Admin@123"); /* or page.locator("xpath=//input[@type='email']"); */
			
			//---------------- GET BY TEXT---------------
			
//			page.getByText("Sign in").nth(1).click();          //here resolving multiple element (e.g, on page got multiple same string "Sign in")
			page.getByText("LOG IN").last().click();
			PlaywrightAssertions.assertThat(page.getByText("Dashboard")).containsText("Dashboard");
			System.out.println("Welcom to home page");
			
			page.locator(".sb-avatar").click();
			page.locator("//a[@href='#/logout']").click();
			System.out.println("Logout successfully done !!");
			
			
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
		finally {
//			page.close();
//			browser.close();
			
		}
		
		
	}

}
