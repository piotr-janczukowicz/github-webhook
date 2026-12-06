package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitHubWebhookPackageVersionContainerMetadataBuilder {

    private Map<String, Object> labels;
    private Map<String, Object> manifest;
    private GitHubWebhookPackageVersionContainerMetadataTag tag;

    private GitHubWebhookPackageVersionContainerMetadataBuilder() {}

    public static GitHubWebhookPackageVersionContainerMetadataBuilder builder() {
        return new GitHubWebhookPackageVersionContainerMetadataBuilder();
    }

    public static GitHubWebhookPackageVersionContainerMetadataBuilder builder(final GitHubWebhookPackageVersionContainerMetadata from) {
        return new GitHubWebhookPackageVersionContainerMetadataBuilder()
                .labels(from.labels())
                .manifest(from.manifest())
                .tag(from.tag());
    }

    public GitHubWebhookPackageVersionContainerMetadataBuilder labels(final Map<String, Object> labels) {
        this.labels = labels;
        return this;
    }

    public GitHubWebhookPackageVersionContainerMetadataBuilder manifest(final Map<String, Object> manifest) {
        this.manifest = manifest;
        return this;
    }

    public GitHubWebhookPackageVersionContainerMetadataBuilder tag(final GitHubWebhookPackageVersionContainerMetadataTag tag) {
        this.tag = tag;
        return this;
    }

    public GitHubWebhookPackageVersionContainerMetadata build() {
        return new GitHubWebhookPackageVersionContainerMetadata(labels, manifest, tag);
    }
}
