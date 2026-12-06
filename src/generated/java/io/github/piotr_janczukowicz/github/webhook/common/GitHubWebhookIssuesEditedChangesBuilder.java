package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookIssuesEditedChangesBuilder {

    private GitHubWebhookIssuesEditedChangesBody body;
    private GitHubWebhookIssuesEditedChangesBody title;

    private GitHubWebhookIssuesEditedChangesBuilder() {}

    public static GitHubWebhookIssuesEditedChangesBuilder builder() {
        return new GitHubWebhookIssuesEditedChangesBuilder();
    }

    public static GitHubWebhookIssuesEditedChangesBuilder builder(final GitHubWebhookIssuesEditedChanges from) {
        return new GitHubWebhookIssuesEditedChangesBuilder()
                .body(from.body())
                .title(from.title());
    }

    public GitHubWebhookIssuesEditedChangesBuilder body(final GitHubWebhookIssuesEditedChangesBody body) {
        this.body = body;
        return this;
    }

    public GitHubWebhookIssuesEditedChangesBuilder title(final GitHubWebhookIssuesEditedChangesBody title) {
        this.title = title;
        return this;
    }

    public GitHubWebhookIssuesEditedChanges build() {
        return new GitHubWebhookIssuesEditedChanges(body, title);
    }
}
