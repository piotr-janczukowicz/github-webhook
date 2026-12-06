package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookIssueCommentEditedChangesBuilder {

    private GitHubWebhookIssuesEditedChangesBody body;

    private GitHubWebhookIssueCommentEditedChangesBuilder() {}

    public static GitHubWebhookIssueCommentEditedChangesBuilder builder() {
        return new GitHubWebhookIssueCommentEditedChangesBuilder();
    }

    public static GitHubWebhookIssueCommentEditedChangesBuilder builder(final GitHubWebhookIssueCommentEditedChanges from) {
        return new GitHubWebhookIssueCommentEditedChangesBuilder()
                .body(from.body());
    }

    public GitHubWebhookIssueCommentEditedChangesBuilder body(final GitHubWebhookIssuesEditedChangesBody body) {
        this.body = body;
        return this;
    }

    public GitHubWebhookIssueCommentEditedChanges build() {
        return new GitHubWebhookIssueCommentEditedChanges(body);
    }
}
