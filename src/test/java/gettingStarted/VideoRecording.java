package gettingStarted;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.FileChooser;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class VideoRecording {

	public static void main(String[] args) throws InterruptedException {
		
			Browser browser = Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));
			
	        // Create context with video recording enabled
	        BrowserContext context = browser.newContext(new Browser.NewContextOptions()
	                .setRecordVideoDir(Paths.get("videos/"))  // folder
	                .setRecordVideoSize(1280, 720));           // optional size

	        Page page = context.newPage();
	 
	 		
			page.navigate("https://the-internet.herokuapp.com/upload");
			
			
			FileChooser filechooser = page.waitForFileChooser(()-> page.locator("#drag-drop-upload").click());
			Path []files = {
					Paths.get("C:/Users/greylabs/Pictures/download (1).jpg"),
					Paths.get("C:/Users/greylabs/Pictures/download (2).jpg"),
					Paths.get("C:/Users/greylabs/Pictures/download (3).jpg")
				};
			filechooser.setFiles(files);
			
			Path videoFile = page.video().path();
			System.out.println("Video saved at: " + videoFile);
		}
		       
}

