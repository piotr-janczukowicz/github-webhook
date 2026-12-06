package io.github.piotr_janczukowicz.github.webhook.projectsv2item;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookProjectsV2ItemArchivedChangesBuilder {

    private GitHubWebhookProjectsV2ItemArchivedChangesArchivedAt archivedAt;

    private GitHubWebhookProjectsV2ItemArchivedChangesBuilder() {}

    public static GitHubWebhookProjectsV2ItemArchivedChangesBuilder builder() {
        return new GitHubWebhookProjectsV2ItemArchivedChangesBuilder();
    }

    public static GitHubWebhookProjectsV2ItemArchivedChangesBuilder builder(final GitHubWebhookProjectsV2ItemArchivedChanges from) {
        return new GitHubWebhookProjectsV2ItemArchivedChangesBuilder()
                .archivedAt(from.archivedAt());
    }

    public GitHubWebhookProjectsV2ItemArchivedChangesBuilder archivedAt(final GitHubWebhookProjectsV2ItemArchivedChangesArchivedAt archivedAt) {
        this.archivedAt = archivedAt;
        return this;
    }

    public GitHubWebhookProjectsV2ItemArchivedChanges build() {
        return new GitHubWebhookProjectsV2ItemArchivedChanges(archivedAt);
    }
}
