import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class Browserlaunch {
    public static void main(String [] args)
    {
        Playwright playwright= Playwright.create();
        Browser browser=playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        Page page= browser.newPage();
        page.navigate("https://www.amazon.in/");
        String url=page.url();
        System.out.println("The url is: "+url);
        String title= page.title();
       // String url=page.url();
        System.out.println("The title is: "+title);
        browser.close();
        playwright.close();
    }
}
