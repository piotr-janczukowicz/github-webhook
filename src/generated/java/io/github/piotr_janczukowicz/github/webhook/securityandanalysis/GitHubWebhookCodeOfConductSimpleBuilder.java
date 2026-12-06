package io.github.piotr_janczukowicz.github.webhook.securityandanalysis;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookCodeOfConductSimpleBuilder {

    private String url;
    private String key;
    private String name;
    private String htmlUrl;

    private GitHubWebhookCodeOfConductSimpleBuilder() {}

    public static GitHubWebhookCodeOfConductSimpleBuilder builder() {
        return new GitHubWebhookCodeOfConductSimpleBuilder();
    }

    public static GitHubWebhookCodeOfConductSimpleBuilder builder(final GitHubWebhookCodeOfConductSimple from) {
        return new GitHubWebhookCodeOfConductSimpleBuilder()
                .url(from.url())
                .key(from.key())
                .name(from.name())
                .htmlUrl(from.htmlUrl());
    }

    public GitHubWebhookCodeOfConductSimpleBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookCodeOfConductSimpleBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitHubWebhookCodeOfConductSimpleBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookCodeOfConductSimpleBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookCodeOfConductSimple build() {
        return new GitHubWebhookCodeOfConductSimple(url, key, name, htmlUrl);
    }
}
