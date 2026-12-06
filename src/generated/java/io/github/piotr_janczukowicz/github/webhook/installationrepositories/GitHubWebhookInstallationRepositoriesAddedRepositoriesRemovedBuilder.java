package io.github.piotr_janczukowicz.github.webhook.installationrepositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookInstallationRepositoriesAddedRepositoriesRemovedBuilder {

    private String fullName;
    private Long id;
    private String name;
    private String nodeId;
    private Boolean isPrivate;

    private GitHubWebhookInstallationRepositoriesAddedRepositoriesRemovedBuilder() {}

    public static GitHubWebhookInstallationRepositoriesAddedRepositoriesRemovedBuilder builder() {
        return new GitHubWebhookInstallationRepositoriesAddedRepositoriesRemovedBuilder();
    }

    public static GitHubWebhookInstallationRepositoriesAddedRepositoriesRemovedBuilder builder(final GitHubWebhookInstallationRepositoriesAddedRepositoriesRemoved from) {
        return new GitHubWebhookInstallationRepositoriesAddedRepositoriesRemovedBuilder()
                .fullName(from.fullName())
                .id(from.id())
                .name(from.name())
                .nodeId(from.nodeId())
                .isPrivate(from.isPrivate());
    }

    public GitHubWebhookInstallationRepositoriesAddedRepositoriesRemovedBuilder fullName(final String fullName) {
        this.fullName = fullName;
        return this;
    }

    public GitHubWebhookInstallationRepositoriesAddedRepositoriesRemovedBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookInstallationRepositoriesAddedRepositoriesRemovedBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookInstallationRepositoriesAddedRepositoriesRemovedBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookInstallationRepositoriesAddedRepositoriesRemovedBuilder isPrivate(final Boolean isPrivate) {
        this.isPrivate = isPrivate;
        return this;
    }

    public GitHubWebhookInstallationRepositoriesAddedRepositoriesRemoved build() {
        return new GitHubWebhookInstallationRepositoriesAddedRepositoriesRemoved(fullName, id, name, nodeId, isPrivate);
    }
}
