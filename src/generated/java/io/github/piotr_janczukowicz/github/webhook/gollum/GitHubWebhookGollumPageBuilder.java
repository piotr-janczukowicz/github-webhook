package io.github.piotr_janczukowicz.github.webhook.gollum;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookGollumPageBuilder {

    private GitHubWebhookGollumPageAction action;
    private String htmlUrl;
    private String pageName;
    private String sha;
    private String summary;
    private String title;

    private GitHubWebhookGollumPageBuilder() {}

    public static GitHubWebhookGollumPageBuilder builder() {
        return new GitHubWebhookGollumPageBuilder();
    }

    public static GitHubWebhookGollumPageBuilder builder(final GitHubWebhookGollumPage from) {
        return new GitHubWebhookGollumPageBuilder()
                .action(from.action())
                .htmlUrl(from.htmlUrl())
                .pageName(from.pageName())
                .sha(from.sha())
                .summary(from.summary())
                .title(from.title());
    }

    public GitHubWebhookGollumPageBuilder action(final GitHubWebhookGollumPageAction action) {
        this.action = action;
        return this;
    }

    public GitHubWebhookGollumPageBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookGollumPageBuilder pageName(final String pageName) {
        this.pageName = pageName;
        return this;
    }

    public GitHubWebhookGollumPageBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubWebhookGollumPageBuilder summary(final String summary) {
        this.summary = summary;
        return this;
    }

    public GitHubWebhookGollumPageBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubWebhookGollumPage build() {
        return new GitHubWebhookGollumPage(action, htmlUrl, pageName, sha, summary, title);
    }
}
