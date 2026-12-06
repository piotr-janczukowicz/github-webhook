package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookRepoRefBuilder {

    private long id;
    private String url;
    private String name;

    private GitHubWebhookRepoRefBuilder() {}

    public static GitHubWebhookRepoRefBuilder builder() {
        return new GitHubWebhookRepoRefBuilder();
    }

    public static GitHubWebhookRepoRefBuilder builder(final GitHubWebhookRepoRef from) {
        return new GitHubWebhookRepoRefBuilder()
                .id(from.id())
                .url(from.url())
                .name(from.name());
    }

    public GitHubWebhookRepoRefBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookRepoRefBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookRepoRefBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookRepoRef build() {
        return new GitHubWebhookRepoRef(id, url, name);
    }
}
