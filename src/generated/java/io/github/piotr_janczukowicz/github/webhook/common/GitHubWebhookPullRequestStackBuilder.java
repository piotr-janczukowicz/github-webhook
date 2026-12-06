package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookPullRequestStackBuilder {

    private GitHubWebhookPullRequestStackBase base;
    private Long size;
    private Integer position;
    private Long id;
    private Integer number;

    private GitHubWebhookPullRequestStackBuilder() {}

    public static GitHubWebhookPullRequestStackBuilder builder() {
        return new GitHubWebhookPullRequestStackBuilder();
    }

    public static GitHubWebhookPullRequestStackBuilder builder(final GitHubWebhookPullRequestStack from) {
        return new GitHubWebhookPullRequestStackBuilder()
                .base(from.base())
                .size(from.size())
                .position(from.position())
                .id(from.id())
                .number(from.number());
    }

    public GitHubWebhookPullRequestStackBuilder base(final GitHubWebhookPullRequestStackBase base) {
        this.base = base;
        return this;
    }

    public GitHubWebhookPullRequestStackBuilder size(final Long size) {
        this.size = size;
        return this;
    }

    public GitHubWebhookPullRequestStackBuilder position(final Integer position) {
        this.position = position;
        return this;
    }

    public GitHubWebhookPullRequestStackBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookPullRequestStackBuilder number(final Integer number) {
        this.number = number;
        return this;
    }

    public GitHubWebhookPullRequestStack build() {
        return new GitHubWebhookPullRequestStack(base, size, position, id, number);
    }
}
