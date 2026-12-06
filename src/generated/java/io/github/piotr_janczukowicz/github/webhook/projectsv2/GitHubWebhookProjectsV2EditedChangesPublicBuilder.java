package io.github.piotr_janczukowicz.github.webhook.projectsv2;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookProjectsV2EditedChangesPublicBuilder {

    private Boolean from;
    private Boolean to;

    private GitHubWebhookProjectsV2EditedChangesPublicBuilder() {}

    public static GitHubWebhookProjectsV2EditedChangesPublicBuilder builder() {
        return new GitHubWebhookProjectsV2EditedChangesPublicBuilder();
    }

    public static GitHubWebhookProjectsV2EditedChangesPublicBuilder builder(final GitHubWebhookProjectsV2EditedChangesPublic source) {
        return new GitHubWebhookProjectsV2EditedChangesPublicBuilder()
                .from(source.from())
                .to(source.to());
    }

    public GitHubWebhookProjectsV2EditedChangesPublicBuilder from(final Boolean from) {
        this.from = from;
        return this;
    }

    public GitHubWebhookProjectsV2EditedChangesPublicBuilder to(final Boolean to) {
        this.to = to;
        return this;
    }

    public GitHubWebhookProjectsV2EditedChangesPublic build() {
        return new GitHubWebhookProjectsV2EditedChangesPublic(from, to);
    }
}
