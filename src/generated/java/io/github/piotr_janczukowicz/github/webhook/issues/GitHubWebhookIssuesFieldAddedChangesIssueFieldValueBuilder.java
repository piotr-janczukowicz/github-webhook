package io.github.piotr_janczukowicz.github.webhook.issues;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookIssuesFieldAddedChangesIssueFieldValueBuilder {

    private GitHubWebhookIssuesFieldAddedIssueFieldValue from;

    private GitHubWebhookIssuesFieldAddedChangesIssueFieldValueBuilder() {}

    public static GitHubWebhookIssuesFieldAddedChangesIssueFieldValueBuilder builder() {
        return new GitHubWebhookIssuesFieldAddedChangesIssueFieldValueBuilder();
    }

    public static GitHubWebhookIssuesFieldAddedChangesIssueFieldValueBuilder builder(final GitHubWebhookIssuesFieldAddedChangesIssueFieldValue source) {
        return new GitHubWebhookIssuesFieldAddedChangesIssueFieldValueBuilder()
                .from(source.from());
    }

    public GitHubWebhookIssuesFieldAddedChangesIssueFieldValueBuilder from(final GitHubWebhookIssuesFieldAddedIssueFieldValue from) {
        this.from = from;
        return this;
    }

    public GitHubWebhookIssuesFieldAddedChangesIssueFieldValue build() {
        return new GitHubWebhookIssuesFieldAddedChangesIssueFieldValue(from);
    }
}
