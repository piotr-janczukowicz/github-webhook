package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookSimpleInstallationBuilder {

    private long id;
    private String nodeId;

    private GitHubWebhookSimpleInstallationBuilder() {}

    public static GitHubWebhookSimpleInstallationBuilder builder() {
        return new GitHubWebhookSimpleInstallationBuilder();
    }

    public static GitHubWebhookSimpleInstallationBuilder builder(final GitHubWebhookSimpleInstallation from) {
        return new GitHubWebhookSimpleInstallationBuilder()
                .id(from.id())
                .nodeId(from.nodeId());
    }

    public GitHubWebhookSimpleInstallationBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookSimpleInstallationBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookSimpleInstallation build() {
        return new GitHubWebhookSimpleInstallation(id, nodeId);
    }
}
