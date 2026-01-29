package dev.prj.components;

import com.microsoft.playwright.Locator;
import dev.prj.domain.Job;

public class JobCard {

  public static Job from(Locator card) {
    return new Job(
//      card.locator("h2").innerText(),
//      card.locator(".budget").innerText()
    );
  }
}