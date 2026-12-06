package io.github.piotr_janczukowicz.github.webhook.issues;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueStatus;

@Generated
public final class GitHubWebhookIssuesStatusChangedChangesStatusBuilder {

    private GitHubWebhookIssueStatus from;

    private GitHubWebhookIssuesStatusChangedChangesStatusBuilder() {}

    public static GitHubWebhookIssuesStatusChangedChangesStatusBuilder builder() {
        return new GitHubWebhookIssuesStatusChangedChangesStatusBuilder();
    }

    public static GitHubWebhookIssuesStatusChangedChangesStatusBuilder builder(final GitHubWebhookIssuesStatusChangedChangesStatus source) {
        return new GitHubWebhookIssuesStatusChangedChangesStatusBuilder()
                .from(source.from());
    }

    public GitHubWebhookIssuesStatusChangedChangesStatusBuilder from(final GitHubWebhookIssueStatus from) {
        this.from = from;
        return this;
    }

    public GitHubWebhookIssuesStatusChangedChangesStatus build() {
        return new GitHubWebhookIssuesStatusChangedChangesStatus(from);
    }
}
