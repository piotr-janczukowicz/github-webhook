package io.github.piotr_janczukowicz.github.webhook.issues;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookIssuesFieldAddedIssueFieldValueOptionBuilder {

    private Long id;
    private String name;
    private String color;
    private String description;

    private GitHubWebhookIssuesFieldAddedIssueFieldValueOptionBuilder() {}

    public static GitHubWebhookIssuesFieldAddedIssueFieldValueOptionBuilder builder() {
        return new GitHubWebhookIssuesFieldAddedIssueFieldValueOptionBuilder();
    }

    public static GitHubWebhookIssuesFieldAddedIssueFieldValueOptionBuilder builder(final GitHubWebhookIssuesFieldAddedIssueFieldValueOption from) {
        return new GitHubWebhookIssuesFieldAddedIssueFieldValueOptionBuilder()
                .id(from.id())
                .name(from.name())
                .color(from.color())
                .description(from.description());
    }

    public GitHubWebhookIssuesFieldAddedIssueFieldValueOptionBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookIssuesFieldAddedIssueFieldValueOptionBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookIssuesFieldAddedIssueFieldValueOptionBuilder color(final String color) {
        this.color = color;
        return this;
    }

    public GitHubWebhookIssuesFieldAddedIssueFieldValueOptionBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookIssuesFieldAddedIssueFieldValueOption build() {
        return new GitHubWebhookIssuesFieldAddedIssueFieldValueOption(id, name, color, description);
    }
}
