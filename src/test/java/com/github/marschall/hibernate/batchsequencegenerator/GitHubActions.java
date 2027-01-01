package com.github.marschall.hibernate.batchsequencegenerator;
public final class GitHubActions {

  private GitHubActions() {
    throw new AssertionError("not instantiable");
  }

  public static boolean isGitHubActions() {
    return System.getenv().getOrDefault("GITHUB_ACTIONS", "false").equals("true");
  }

}
