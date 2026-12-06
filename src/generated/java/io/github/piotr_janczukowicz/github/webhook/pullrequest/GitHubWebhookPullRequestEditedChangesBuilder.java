package io.github.piotr_janczukowicz.github.webhook.pullrequest;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssuesEditedChangesBody;

@Generated
public final class GitHubWebhookPullRequestEditedChangesBuilder {

    private GitHubWebhookPullRequestEditedChangesBase base;
    private GitHubWebhookIssuesEditedChangesBody body;
    private GitHubWebhookIssuesEditedChangesBody title;

    private GitHubWebhookPullRequestEditedChangesBuilder() {}

    public static GitHubWebhookPullRequestEditedChangesBuilder builder() {
        return new GitHubWebhookPullRequestEditedChangesBuilder();
    }

    public static GitHubWebhookPullRequestEditedChangesBuilder builder(final GitHubWebhookPullRequestEditedChanges from) {
        return new GitHubWebhookPullRequestEditedChangesBuilder()
                .base(from.base())
                .body(from.body())
                .title(from.title());
    }

    public GitHubWebhookPullRequestEditedChangesBuilder base(final GitHubWebhookPullRequestEditedChangesBase base) {
        this.base = base;
        return this;
    }

    public GitHubWebhookPullRequestEditedChangesBuilder body(final GitHubWebhookIssuesEditedChangesBody body) {
        this.body = body;
        return this;
    }

    public GitHubWebhookPullRequestEditedChangesBuilder title(final GitHubWebhookIssuesEditedChangesBody title) {
        this.title = title;
        return this;
    }

    public GitHubWebhookPullRequestEditedChanges build() {
        return new GitHubWebhookPullRequestEditedChanges(base, body, title);
    }
}
