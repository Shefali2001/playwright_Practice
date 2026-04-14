//-->>file uploading :::
//1) if we have input tag : <input id="file-upload" type="file" name="file">
//  		use >> page.locator("#file-upload").setInputFiles(Paths.get(System.getProperty("user.dir")+"/src/test/resources/imageFiles/download (1).jpg"));
//
//2) if we have not any input tag : <div class="dz-success-mark dz-clickable dz-started" id="drag-drop-upload">…</div>


package gettingStarted;

import java.nio.file.Path;
import java.nio.file.Paths;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.FileChooser;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class UploadFile {

	public static void main(String[] args) {
		try {
			Browser browser = Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));
			Page page = browser.newPage();
			page.navigate("https://the-internet.herokuapp.com/upload");
			
			//>>>>>>>>>>>>>>> for single file uploading <<<<<<<<<<<<<<<<
			
			//page.locator("#file-upload").setInputFiles(Paths.get("C:/Users/greylabs/Pictures/download (1).jpg"));
			//page.locator("#file-upload").setInputFiles(Paths.get(System.getProperty("user.dir")+"/src/test/resources/imageFiles/download (1).jpg"));
			
			//>>>>>>>>>>>>>>>>>>>>>>> for multiple file uploading <<<<<<<<<<<<<
			
//			Path []files = {
//					Paths.get(System.getProperty("user.dir")+"/src/test/resources/imageFiles/download (1).jpg"),
//					Paths.get(System.getProperty("user.dir")+"/src/test/resources/imageFiles/download (2).jpg"),
//					Paths.get(System.getProperty("user.dir")+"/src/test/resources/imageFiles/download (3).jpg")
//			};
//			page.locator("#file-upload").setInputFiles(files);
			
			// for remove an uploaded file
//			Thread.sleep(3000);
//			page.locator("#file-upload").setInputFiles(new Path[0]);
			
			FileChooser filechooser = page.waitForFileChooser(()-> page.locator("#drag-drop-upload").click());
			Path []files = {
					Paths.get("C:/Users/greylabs/Pictures/download (1).jpg"),
					Paths.get("C:/Users/greylabs/Pictures/download (2).jpg"),
					Paths.get("C:/Users/greylabs/Pictures/download (3).jpg")
				};
			filechooser.setFiles(files);
		}
		catch(Exception e)
		{
			System.out.println(e);
		}

	}

}
