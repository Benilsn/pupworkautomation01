package dev.prj.runner;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import dev.prj.pages.UpworkPage;

import java.nio.file.Paths;

public class Runner {

  public static void main(String[] args) {
    try (Playwright playwright = Playwright.create()) {

      BrowserContext context =
        playwright
          .chromium()
          .launchPersistentContext(
            Paths.get("upwork-profile"),
            new BrowserType
              .LaunchPersistentContextOptions()
              .setHeadless(false)
              .setExecutablePath(
                Paths.get("C:/Program Files (x86)/Microsoft/Edge/Application/msedge.exe")
              )
          );

      Page page = context.newPage();
      UpworkPage upworkPage = new UpworkPage(page);

      upworkPage.open();

      //Manual Login
      page.waitForTimeout(30000);

      upworkPage.jobSearch().open();

      System.out.println("Page title: " + page.title());
    }
  }
}
