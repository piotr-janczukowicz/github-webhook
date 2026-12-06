package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookSubIssuesSummaryBuilder {

    private int total;
    private int completed;
    private int percentCompleted;

    private GitHubWebhookSubIssuesSummaryBuilder() {}

    public static GitHubWebhookSubIssuesSummaryBuilder builder() {
        return new GitHubWebhookSubIssuesSummaryBuilder();
    }

    public static GitHubWebhookSubIssuesSummaryBuilder builder(final GitHubWebhookSubIssuesSummary from) {
        return new GitHubWebhookSubIssuesSummaryBuilder()
                .total(from.total())
                .completed(from.completed())
                .percentCompleted(from.percentCompleted());
    }

    public GitHubWebhookSubIssuesSummaryBuilder total(final int total) {
        this.total = total;
        return this;
    }

    public GitHubWebhookSubIssuesSummaryBuilder completed(final int completed) {
        this.completed = completed;
        return this;
    }

    public GitHubWebhookSubIssuesSummaryBuilder percentCompleted(final int percentCompleted) {
        this.percentCompleted = percentCompleted;
        return this;
    }

    public GitHubWebhookSubIssuesSummary build() {
        return new GitHubWebhookSubIssuesSummary(total, completed, percentCompleted);
    }
}
