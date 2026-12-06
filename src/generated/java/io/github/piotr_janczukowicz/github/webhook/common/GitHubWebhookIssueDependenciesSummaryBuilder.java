package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookIssueDependenciesSummaryBuilder {

    private int blockedBy;
    private int blocking;
    private int totalBlockedBy;
    private int totalBlocking;

    private GitHubWebhookIssueDependenciesSummaryBuilder() {}

    public static GitHubWebhookIssueDependenciesSummaryBuilder builder() {
        return new GitHubWebhookIssueDependenciesSummaryBuilder();
    }

    public static GitHubWebhookIssueDependenciesSummaryBuilder builder(final GitHubWebhookIssueDependenciesSummary from) {
        return new GitHubWebhookIssueDependenciesSummaryBuilder()
                .blockedBy(from.blockedBy())
                .blocking(from.blocking())
                .totalBlockedBy(from.totalBlockedBy())
                .totalBlocking(from.totalBlocking());
    }

    public GitHubWebhookIssueDependenciesSummaryBuilder blockedBy(final int blockedBy) {
        this.blockedBy = blockedBy;
        return this;
    }

    public GitHubWebhookIssueDependenciesSummaryBuilder blocking(final int blocking) {
        this.blocking = blocking;
        return this;
    }

    public GitHubWebhookIssueDependenciesSummaryBuilder totalBlockedBy(final int totalBlockedBy) {
        this.totalBlockedBy = totalBlockedBy;
        return this;
    }

    public GitHubWebhookIssueDependenciesSummaryBuilder totalBlocking(final int totalBlocking) {
        this.totalBlocking = totalBlocking;
        return this;
    }

    public GitHubWebhookIssueDependenciesSummary build() {
        return new GitHubWebhookIssueDependenciesSummary(blockedBy, blocking, totalBlockedBy, totalBlocking);
    }
}
