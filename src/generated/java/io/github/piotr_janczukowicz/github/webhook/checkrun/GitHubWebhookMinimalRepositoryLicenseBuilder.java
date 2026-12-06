package io.github.piotr_janczukowicz.github.webhook.checkrun;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookMinimalRepositoryLicenseBuilder {

    private String key;
    private String name;
    private String spdxId;
    private String url;
    private String nodeId;

    private GitHubWebhookMinimalRepositoryLicenseBuilder() {}

    public static GitHubWebhookMinimalRepositoryLicenseBuilder builder() {
        return new GitHubWebhookMinimalRepositoryLicenseBuilder();
    }

    public static GitHubWebhookMinimalRepositoryLicenseBuilder builder(final GitHubWebhookMinimalRepositoryLicense from) {
        return new GitHubWebhookMinimalRepositoryLicenseBuilder()
                .key(from.key())
                .name(from.name())
                .spdxId(from.spdxId())
                .url(from.url())
                .nodeId(from.nodeId());
    }

    public GitHubWebhookMinimalRepositoryLicenseBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitHubWebhookMinimalRepositoryLicenseBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookMinimalRepositoryLicenseBuilder spdxId(final String spdxId) {
        this.spdxId = spdxId;
        return this;
    }

    public GitHubWebhookMinimalRepositoryLicenseBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookMinimalRepositoryLicenseBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookMinimalRepositoryLicense build() {
        return new GitHubWebhookMinimalRepositoryLicense(key, name, spdxId, url, nodeId);
    }
}
