package io.github.piotr_janczukowicz.github.webhook.issues;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookIssuesFieldAddedChangesBuilder {

    private GitHubWebhookIssuesFieldAddedChangesIssueFieldValue issueFieldValue;

    private GitHubWebhookIssuesFieldAddedChangesBuilder() {}

    public static GitHubWebhookIssuesFieldAddedChangesBuilder builder() {
        return new GitHubWebhookIssuesFieldAddedChangesBuilder();
    }

    public static GitHubWebhookIssuesFieldAddedChangesBuilder builder(final GitHubWebhookIssuesFieldAddedChanges from) {
        return new GitHubWebhookIssuesFieldAddedChangesBuilder()
                .issueFieldValue(from.issueFieldValue());
    }

    public GitHubWebhookIssuesFieldAddedChangesBuilder issueFieldValue(final GitHubWebhookIssuesFieldAddedChangesIssueFieldValue issueFieldValue) {
        this.issueFieldValue = issueFieldValue;
        return this;
    }

    public GitHubWebhookIssuesFieldAddedChanges build() {
        return new GitHubWebhookIssuesFieldAddedChanges(issueFieldValue);
    }
}
