package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookPackageVersionContainerMetadataTagBuilder {

    private String digest;
    private String name;

    private GitHubWebhookPackageVersionContainerMetadataTagBuilder() {}

    public static GitHubWebhookPackageVersionContainerMetadataTagBuilder builder() {
        return new GitHubWebhookPackageVersionContainerMetadataTagBuilder();
    }

    public static GitHubWebhookPackageVersionContainerMetadataTagBuilder builder(final GitHubWebhookPackageVersionContainerMetadataTag from) {
        return new GitHubWebhookPackageVersionContainerMetadataTagBuilder()
                .digest(from.digest())
                .name(from.name());
    }

    public GitHubWebhookPackageVersionContainerMetadataTagBuilder digest(final String digest) {
        this.digest = digest;
        return this;
    }

    public GitHubWebhookPackageVersionContainerMetadataTagBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookPackageVersionContainerMetadataTag build() {
        return new GitHubWebhookPackageVersionContainerMetadataTag(digest, name);
    }
}
