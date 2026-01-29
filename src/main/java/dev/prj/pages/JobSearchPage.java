package dev.prj.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class JobSearchPage {

  private final Page page;

  public JobSearchPage(Page page) {
    this.page = page;
  }

  public void open() {
    page.navigate("https://www.upwork.com/nx/search/jobs");
  }

  public Locator jobCards() {
    return page.locator("article[data-test='job-tile']");
  }

}
