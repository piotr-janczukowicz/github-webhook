package io.github.piotr_janczukowicz.github.webhook.projectsv2item;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubWebhookProjectsV2ItemArchivedChangesArchivedAtBuilder {

    private Instant from;
    private Instant to;

    private GitHubWebhookProjectsV2ItemArchivedChangesArchivedAtBuilder() {}

    public static GitHubWebhookProjectsV2ItemArchivedChangesArchivedAtBuilder builder() {
        return new GitHubWebhookProjectsV2ItemArchivedChangesArchivedAtBuilder();
    }

    public static GitHubWebhookProjectsV2ItemArchivedChangesArchivedAtBuilder builder(final GitHubWebhookProjectsV2ItemArchivedChangesArchivedAt source) {
        return new GitHubWebhookProjectsV2ItemArchivedChangesArchivedAtBuilder()
                .from(source.from())
                .to(source.to());
    }

    public GitHubWebhookProjectsV2ItemArchivedChangesArchivedAtBuilder from(final Instant from) {
        this.from = from;
        return this;
    }

    public GitHubWebhookProjectsV2ItemArchivedChangesArchivedAtBuilder to(final Instant to) {
        this.to = to;
        return this;
    }

    public GitHubWebhookProjectsV2ItemArchivedChangesArchivedAt build() {
        return new GitHubWebhookProjectsV2ItemArchivedChangesArchivedAt(from, to);
    }
}
