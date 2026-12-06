package io.github.piotr_janczukowicz.github.webhook.checkrun;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookCodeOfConductBuilder {

    private String key;
    private String name;
    private String url;
    private String body;
    private String htmlUrl;

    private GitHubWebhookCodeOfConductBuilder() {}

    public static GitHubWebhookCodeOfConductBuilder builder() {
        return new GitHubWebhookCodeOfConductBuilder();
    }

    public static GitHubWebhookCodeOfConductBuilder builder(final GitHubWebhookCodeOfConduct from) {
        return new GitHubWebhookCodeOfConductBuilder()
                .key(from.key())
                .name(from.name())
                .url(from.url())
                .body(from.body())
                .htmlUrl(from.htmlUrl());
    }

    public GitHubWebhookCodeOfConductBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitHubWebhookCodeOfConductBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookCodeOfConductBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookCodeOfConductBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubWebhookCodeOfConductBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookCodeOfConduct build() {
        return new GitHubWebhookCodeOfConduct(key, name, url, body, htmlUrl);
    }
}
