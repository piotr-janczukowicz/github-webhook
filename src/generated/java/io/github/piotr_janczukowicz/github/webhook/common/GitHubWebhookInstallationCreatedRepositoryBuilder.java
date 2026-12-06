package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookInstallationCreatedRepositoryBuilder {

    private String fullName;
    private long id;
    private String name;
    private String nodeId;
    private boolean isPrivate;

    private GitHubWebhookInstallationCreatedRepositoryBuilder() {}

    public static GitHubWebhookInstallationCreatedRepositoryBuilder builder() {
        return new GitHubWebhookInstallationCreatedRepositoryBuilder();
    }

    public static GitHubWebhookInstallationCreatedRepositoryBuilder builder(final GitHubWebhookInstallationCreatedRepository from) {
        return new GitHubWebhookInstallationCreatedRepositoryBuilder()
                .fullName(from.fullName())
                .id(from.id())
                .name(from.name())
                .nodeId(from.nodeId())
                .isPrivate(from.isPrivate());
    }

    public GitHubWebhookInstallationCreatedRepositoryBuilder fullName(final String fullName) {
        this.fullName = fullName;
        return this;
    }

    public GitHubWebhookInstallationCreatedRepositoryBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookInstallationCreatedRepositoryBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookInstallationCreatedRepositoryBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookInstallationCreatedRepositoryBuilder isPrivate(final boolean isPrivate) {
        this.isPrivate = isPrivate;
        return this;
    }

    public GitHubWebhookInstallationCreatedRepository build() {
        return new GitHubWebhookInstallationCreatedRepository(fullName, id, name, nodeId, isPrivate);
    }
}
