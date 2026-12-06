package io.github.piotr_janczukowicz.github.webhook.registrypackage;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookRegistryPackagePublishedRegistryPackageRegistryBuilder {

    private String aboutUrl;
    private String name;
    private String type;
    private String url;
    private String vendor;

    private GitHubWebhookRegistryPackagePublishedRegistryPackageRegistryBuilder() {}

    public static GitHubWebhookRegistryPackagePublishedRegistryPackageRegistryBuilder builder() {
        return new GitHubWebhookRegistryPackagePublishedRegistryPackageRegistryBuilder();
    }

    public static GitHubWebhookRegistryPackagePublishedRegistryPackageRegistryBuilder builder(final GitHubWebhookRegistryPackagePublishedRegistryPackageRegistry from) {
        return new GitHubWebhookRegistryPackagePublishedRegistryPackageRegistryBuilder()
                .aboutUrl(from.aboutUrl())
                .name(from.name())
                .type(from.type())
                .url(from.url())
                .vendor(from.vendor());
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackageRegistryBuilder aboutUrl(final String aboutUrl) {
        this.aboutUrl = aboutUrl;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackageRegistryBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackageRegistryBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackageRegistryBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackageRegistryBuilder vendor(final String vendor) {
        this.vendor = vendor;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedRegistryPackageRegistry build() {
        return new GitHubWebhookRegistryPackagePublishedRegistryPackageRegistry(aboutUrl, name, type, url, vendor);
    }
}
