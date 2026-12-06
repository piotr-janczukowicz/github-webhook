package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookLicenseBuilder {

    private String key;
    private String name;
    private String nodeId;
    private String spdxId;
    private String url;

    private GitHubWebhookLicenseBuilder() {}

    public static GitHubWebhookLicenseBuilder builder() {
        return new GitHubWebhookLicenseBuilder();
    }

    public static GitHubWebhookLicenseBuilder builder(final GitHubWebhookLicense from) {
        return new GitHubWebhookLicenseBuilder()
                .key(from.key())
                .name(from.name())
                .nodeId(from.nodeId())
                .spdxId(from.spdxId())
                .url(from.url());
    }

    public GitHubWebhookLicenseBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitHubWebhookLicenseBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookLicenseBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookLicenseBuilder spdxId(final String spdxId) {
        this.spdxId = spdxId;
        return this;
    }

    public GitHubWebhookLicenseBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookLicense build() {
        return new GitHubWebhookLicense(key, name, nodeId, spdxId, url);
    }
}
