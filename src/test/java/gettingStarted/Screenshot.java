package gettingStarted;

import java.io.File;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.microsoft.playwright.*;

public class Screenshot {

    public static void main(String[] args) {

    	Browser browser = Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));
		Page page = browser.newPage();
		page.navigate("https://www.redbus.in/");

        // Create timestamp
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());

        // Create folder if not exists
        File dir = new File("screenshots");
        if (!dir.exists()) {
            dir.mkdirs();
        }

        // Correct relative file path
        String filePath = "screenshots/" + timestamp + ".png";

        // Take full page screenshot
        page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get(filePath)).setFullPage(true));

        System.out.println("Screenshot saved at: " + filePath);

        browser.close();
    }
}
