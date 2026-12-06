package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookIssuesEditedChangesBodyBuilder {

    private String from;

    private GitHubWebhookIssuesEditedChangesBodyBuilder() {}

    public static GitHubWebhookIssuesEditedChangesBodyBuilder builder() {
        return new GitHubWebhookIssuesEditedChangesBodyBuilder();
    }

    public static GitHubWebhookIssuesEditedChangesBodyBuilder builder(final GitHubWebhookIssuesEditedChangesBody source) {
        return new GitHubWebhookIssuesEditedChangesBodyBuilder()
                .from(source.from());
    }

    public GitHubWebhookIssuesEditedChangesBodyBuilder from(final String from) {
        this.from = from;
        return this;
    }

    public GitHubWebhookIssuesEditedChangesBody build() {
        return new GitHubWebhookIssuesEditedChangesBody(from);
    }
}
