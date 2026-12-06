package io.github.piotr_janczukowicz.github.webhook.projectcard;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookProjectCardMovedChangesBuilder {

    private GitHubWebhookProjectCardMovedChangesColumnId columnId;

    private GitHubWebhookProjectCardMovedChangesBuilder() {}

    public static GitHubWebhookProjectCardMovedChangesBuilder builder() {
        return new GitHubWebhookProjectCardMovedChangesBuilder();
    }

    public static GitHubWebhookProjectCardMovedChangesBuilder builder(final GitHubWebhookProjectCardMovedChanges from) {
        return new GitHubWebhookProjectCardMovedChangesBuilder()
                .columnId(from.columnId());
    }

    public GitHubWebhookProjectCardMovedChangesBuilder columnId(final GitHubWebhookProjectCardMovedChangesColumnId columnId) {
        this.columnId = columnId;
        return this;
    }

    public GitHubWebhookProjectCardMovedChanges build() {
        return new GitHubWebhookProjectCardMovedChanges(columnId);
    }
}
