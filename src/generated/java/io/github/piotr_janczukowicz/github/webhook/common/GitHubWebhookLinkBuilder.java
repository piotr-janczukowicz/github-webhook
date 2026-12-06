package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookLinkBuilder {

    private String href;

    private GitHubWebhookLinkBuilder() {}

    public static GitHubWebhookLinkBuilder builder() {
        return new GitHubWebhookLinkBuilder();
    }

    public static GitHubWebhookLinkBuilder builder(final GitHubWebhookLink from) {
        return new GitHubWebhookLinkBuilder()
                .href(from.href());
    }

    public GitHubWebhookLinkBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public GitHubWebhookLink build() {
        return new GitHubWebhookLink(href);
    }
}
