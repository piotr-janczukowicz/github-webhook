package io.github.piotr_janczukowicz.github.webhook.packageevents;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookPackageUpdatedPackageRegistryBuilder {

    private String aboutUrl;
    private String name;
    private String type;
    private String url;
    private String vendor;

    private GitHubWebhookPackageUpdatedPackageRegistryBuilder() {}

    public static GitHubWebhookPackageUpdatedPackageRegistryBuilder builder() {
        return new GitHubWebhookPackageUpdatedPackageRegistryBuilder();
    }

    public static GitHubWebhookPackageUpdatedPackageRegistryBuilder builder(final GitHubWebhookPackageUpdatedPackageRegistry from) {
        return new GitHubWebhookPackageUpdatedPackageRegistryBuilder()
                .aboutUrl(from.aboutUrl())
                .name(from.name())
                .type(from.type())
                .url(from.url())
                .vendor(from.vendor());
    }

    public GitHubWebhookPackageUpdatedPackageRegistryBuilder aboutUrl(final String aboutUrl) {
        this.aboutUrl = aboutUrl;
        return this;
    }

    public GitHubWebhookPackageUpdatedPackageRegistryBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookPackageUpdatedPackageRegistryBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookPackageUpdatedPackageRegistryBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookPackageUpdatedPackageRegistryBuilder vendor(final String vendor) {
        this.vendor = vendor;
        return this;
    }

    public GitHubWebhookPackageUpdatedPackageRegistry build() {
        return new GitHubWebhookPackageUpdatedPackageRegistry(aboutUrl, name, type, url, vendor);
    }
}
