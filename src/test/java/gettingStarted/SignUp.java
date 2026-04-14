package gettingStarted;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import com.github.javafaker.Faker;


public class SignUp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			
			
			Browser browser = Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));
			Page page = browser.newPage();
			page.navigate("https://freelance-learn-automation.vercel.app/login");
			page.getByText("New user? Signup").click();
			
			//assert for correct page is showing or not
			PlaywrightAssertions.assertThat(page.getByText("Sign Up").nth(0)).hasText("Sign Up");
			page.pause();
			
			//-----------------------fill the form----------------
			
			//page.locator("#name").fill("shefali prajapati");
			//page.getByPlaceholder("Email").fill("sss@gmail.com");
			
			//For unique email create >>>>>>>>>>
			//page.getByPlaceholder("Email").fill("automation_"+System.currentTimeMillis()+"@gmail.com");
			
			//Create a unique name and email using faker library >>>>>>>>
			
			page.locator("#name").fill(new Faker().name().fullName());
			page.getByPlaceholder("Email").fill(new Faker().name().firstName()+"_"+new Faker().name().lastName()+ "@gmail.com");
			
			page.locator("#password").fill("Admin@123");
			
			//checked box
			page.locator("xpath=//label[text()='Python']//preceding::input[1]").click();
			PlaywrightAssertions.assertThat(page.locator("xpath=//label[text()='Python']//preceding::input[1]")).isChecked();
			
			page.locator("xpath=//label[text()='Java']//preceding::input[1]").click();
			PlaywrightAssertions.assertThat(page.locator("xpath=//label[text()='Java']//preceding::input[1]")).isChecked();
			
			//Radio button
			page.locator("xpath=//input[@value='Female']").click();
			PlaywrightAssertions.assertThat(page.locator("xpath=//input[@value='Female']")).isChecked();
			
			page.locator("#state").selectOption("Gujarat");
			
			String hobbies[] = {"Playing","Swimming"};
			page.locator("#hobbies").selectOption(hobbies);
			
			//To checked sign up button is enable
			PlaywrightAssertions.assertThat(page.locator(".submit-btn")).isEnabled();
			page.locator(".submit-btn").click();

		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}

}
