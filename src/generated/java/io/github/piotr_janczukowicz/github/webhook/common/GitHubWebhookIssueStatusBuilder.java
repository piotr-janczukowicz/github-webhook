package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookIssueStatusBuilder {

    private long id;
    private String name;
    private String category;

    private GitHubWebhookIssueStatusBuilder() {}

    public static GitHubWebhookIssueStatusBuilder builder() {
        return new GitHubWebhookIssueStatusBuilder();
    }

    public static GitHubWebhookIssueStatusBuilder builder(final GitHubWebhookIssueStatus from) {
        return new GitHubWebhookIssueStatusBuilder()
                .id(from.id())
                .name(from.name())
                .category(from.category());
    }

    public GitHubWebhookIssueStatusBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookIssueStatusBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookIssueStatusBuilder category(final String category) {
        this.category = category;
        return this;
    }

    public GitHubWebhookIssueStatus build() {
        return new GitHubWebhookIssueStatus(id, name, category);
    }
}
