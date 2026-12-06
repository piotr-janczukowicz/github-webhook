package io.github.piotr_janczukowicz.github.webhook.issues;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookIssuesFieldAddedIssueFieldBuilder {

    private long id;
    private String name;
    private GitHubWebhookIssuesFieldAddedIssueFieldFieldType fieldType;

    private GitHubWebhookIssuesFieldAddedIssueFieldBuilder() {}

    public static GitHubWebhookIssuesFieldAddedIssueFieldBuilder builder() {
        return new GitHubWebhookIssuesFieldAddedIssueFieldBuilder();
    }

    public static GitHubWebhookIssuesFieldAddedIssueFieldBuilder builder(final GitHubWebhookIssuesFieldAddedIssueField from) {
        return new GitHubWebhookIssuesFieldAddedIssueFieldBuilder()
                .id(from.id())
                .name(from.name())
                .fieldType(from.fieldType());
    }

    public GitHubWebhookIssuesFieldAddedIssueFieldBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookIssuesFieldAddedIssueFieldBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookIssuesFieldAddedIssueFieldBuilder fieldType(final GitHubWebhookIssuesFieldAddedIssueFieldFieldType fieldType) {
        this.fieldType = fieldType;
        return this;
    }

    public GitHubWebhookIssuesFieldAddedIssueField build() {
        return new GitHubWebhookIssuesFieldAddedIssueField(id, name, fieldType);
    }
}
