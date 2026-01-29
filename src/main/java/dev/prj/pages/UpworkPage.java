package dev.prj.pages;

import com.microsoft.playwright.Page;

public class UpworkPage {

  private final Page page;

  public UpworkPage(Page page) {
    this.page = page;
  }

  public void open() {
    page.navigate("https://www.upwork.com");
  }

  public JobSearchPage jobSearch() {
    return new JobSearchPage(page);
  }

}
