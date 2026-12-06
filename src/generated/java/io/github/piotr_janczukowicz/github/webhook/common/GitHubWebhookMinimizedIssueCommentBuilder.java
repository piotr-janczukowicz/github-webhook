package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookMinimizedIssueCommentBuilder {

    private String reason;

    private GitHubWebhookMinimizedIssueCommentBuilder() {}

    public static GitHubWebhookMinimizedIssueCommentBuilder builder() {
        return new GitHubWebhookMinimizedIssueCommentBuilder();
    }

    public static GitHubWebhookMinimizedIssueCommentBuilder builder(final GitHubWebhookMinimizedIssueComment from) {
        return new GitHubWebhookMinimizedIssueCommentBuilder()
                .reason(from.reason());
    }

    public GitHubWebhookMinimizedIssueCommentBuilder reason(final String reason) {
        this.reason = reason;
        return this;
    }

    public GitHubWebhookMinimizedIssueComment build() {
        return new GitHubWebhookMinimizedIssueComment(reason);
    }
}
