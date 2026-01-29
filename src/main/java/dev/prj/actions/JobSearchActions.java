package dev.prj.actions;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import dev.prj.components.JobCard;
import dev.prj.domain.Job;
import dev.prj.pages.JobSearchPage;
import java.util.ArrayList;
import java.util.List;

public class JobSearchActions {

  private final JobSearchPage page;

  public JobSearchActions(Page page) {
    this.page = new JobSearchPage(page);
  }

  public List<Job> collectJobs() {
    List<Job> jobs = new ArrayList<>();

    for (Locator card : page.jobCards().all()) {
      jobs.add(JobCard.from(card));
    }

    return jobs;
  }
}