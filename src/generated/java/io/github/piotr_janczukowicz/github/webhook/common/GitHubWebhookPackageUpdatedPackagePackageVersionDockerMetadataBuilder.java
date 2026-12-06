package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubWebhookPackageUpdatedPackagePackageVersionDockerMetadataBuilder {

    private List<String> tags;

    private GitHubWebhookPackageUpdatedPackagePackageVersionDockerMetadataBuilder() {}

    public static GitHubWebhookPackageUpdatedPackagePackageVersionDockerMetadataBuilder builder() {
        return new GitHubWebhookPackageUpdatedPackagePackageVersionDockerMetadataBuilder();
    }

    public static GitHubWebhookPackageUpdatedPackagePackageVersionDockerMetadataBuilder builder(final GitHubWebhookPackageUpdatedPackagePackageVersionDockerMetadata from) {
        return new GitHubWebhookPackageUpdatedPackagePackageVersionDockerMetadataBuilder()
                .tags(from.tags());
    }

    public GitHubWebhookPackageUpdatedPackagePackageVersionDockerMetadataBuilder tags(final List<String> tags) {
        this.tags = tags;
        return this;
    }

    public GitHubWebhookPackageUpdatedPackagePackageVersionDockerMetadata build() {
        return new GitHubWebhookPackageUpdatedPackagePackageVersionDockerMetadata(tags);
    }
}
