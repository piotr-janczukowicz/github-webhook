package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookLicenseSimpleBuilder {

    private String key;
    private String name;
    private String url;
    private String spdxId;
    private String nodeId;
    private String htmlUrl;

    private GitHubWebhookLicenseSimpleBuilder() {}

    public static GitHubWebhookLicenseSimpleBuilder builder() {
        return new GitHubWebhookLicenseSimpleBuilder();
    }

    public static GitHubWebhookLicenseSimpleBuilder builder(final GitHubWebhookLicenseSimple from) {
        return new GitHubWebhookLicenseSimpleBuilder()
                .key(from.key())
                .name(from.name())
                .url(from.url())
                .spdxId(from.spdxId())
                .nodeId(from.nodeId())
                .htmlUrl(from.htmlUrl());
    }

    public GitHubWebhookLicenseSimpleBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitHubWebhookLicenseSimpleBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookLicenseSimpleBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookLicenseSimpleBuilder spdxId(final String spdxId) {
        this.spdxId = spdxId;
        return this;
    }

    public GitHubWebhookLicenseSimpleBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookLicenseSimpleBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookLicenseSimple build() {
        return new GitHubWebhookLicenseSimple(key, name, url, spdxId, nodeId, htmlUrl);
    }
}
