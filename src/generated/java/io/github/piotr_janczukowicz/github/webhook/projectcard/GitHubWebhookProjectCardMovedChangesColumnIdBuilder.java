package io.github.piotr_janczukowicz.github.webhook.projectcard;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookProjectCardMovedChangesColumnIdBuilder {

    private long from;

    private GitHubWebhookProjectCardMovedChangesColumnIdBuilder() {}

    public static GitHubWebhookProjectCardMovedChangesColumnIdBuilder builder() {
        return new GitHubWebhookProjectCardMovedChangesColumnIdBuilder();
    }

    public static GitHubWebhookProjectCardMovedChangesColumnIdBuilder builder(final GitHubWebhookProjectCardMovedChangesColumnId source) {
        return new GitHubWebhookProjectCardMovedChangesColumnIdBuilder()
                .from(source.from());
    }

    public GitHubWebhookProjectCardMovedChangesColumnIdBuilder from(final long from) {
        this.from = from;
        return this;
    }

    public GitHubWebhookProjectCardMovedChangesColumnId build() {
        return new GitHubWebhookProjectCardMovedChangesColumnId(from);
    }
}
