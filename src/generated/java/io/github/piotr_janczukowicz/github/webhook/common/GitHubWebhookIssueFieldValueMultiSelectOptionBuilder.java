package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookIssueFieldValueMultiSelectOptionBuilder {

    private long id;
    private String name;
    private String color;

    private GitHubWebhookIssueFieldValueMultiSelectOptionBuilder() {}

    public static GitHubWebhookIssueFieldValueMultiSelectOptionBuilder builder() {
        return new GitHubWebhookIssueFieldValueMultiSelectOptionBuilder();
    }

    public static GitHubWebhookIssueFieldValueMultiSelectOptionBuilder builder(final GitHubWebhookIssueFieldValueMultiSelectOption from) {
        return new GitHubWebhookIssueFieldValueMultiSelectOptionBuilder()
                .id(from.id())
                .name(from.name())
                .color(from.color());
    }

    public GitHubWebhookIssueFieldValueMultiSelectOptionBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookIssueFieldValueMultiSelectOptionBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookIssueFieldValueMultiSelectOptionBuilder color(final String color) {
        this.color = color;
        return this;
    }

    public GitHubWebhookIssueFieldValueMultiSelectOption build() {
        return new GitHubWebhookIssueFieldValueMultiSelectOption(id, name, color);
    }
}
