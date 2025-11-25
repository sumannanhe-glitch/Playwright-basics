import com.microsoft.playwright.*;
import com.microsoft.playwright.options.*;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

import java.nio.file.Paths;
import java.util.*;
import java.util.regex.Pattern;

public class Example {
    public static void main(String[] args) {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
                    .setHeadless(false));
            BrowserContext context = browser.newContext();
            context.tracing().start(new Tracing.StartOptions()
                    .setScreenshots(true)
                    .setSnapshots(true)
                    .setSources(true));
            Page page = context.newPage();
            page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
            page.getByText("Username : Admin").click();
            page.getByText("Username : Admin").click();
            page.getByPlaceholder("Username").click();
            page.getByPlaceholder("Username").fill("Admin");
            page.getByPlaceholder("Password").click();
            page.getByPlaceholder("Password").fill("admin123");
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Login")).click();
            page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Admin")).click();
            page.getByRole(AriaRole.TEXTBOX).nth(1).click();
            page.getByRole(AriaRole.TEXTBOX).nth(1).fill("suman");
            page.locator("form i").first().click();
            page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("Admin")).locator("span").click();
            page.getByPlaceholder("Type for hints...").click();
            page.getByPlaceholder("Type for hints...").fill("suman ");
            page.getByRole(AriaRole.ROW, new Page.GetByRoleOptions().setName(" demouserid Admin Demo Test")).locator("span i").click();

            page.getByPlaceholder("Type for hints...").click();
            page.getByPlaceholder("Type for hints...").fill("suman");
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(" Add")).click();
            page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("My Info")).click();
            page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Dashboard")).click();
            page.locator("div").filter(new Locator.FilterOptions().setHasText(Pattern.compile("^My Actions$"))).nth(1).click();
            context.tracing().stop(new Tracing.StopOptions()
                    .setPath(Paths.get("trace.zip")));
        }
    }
}