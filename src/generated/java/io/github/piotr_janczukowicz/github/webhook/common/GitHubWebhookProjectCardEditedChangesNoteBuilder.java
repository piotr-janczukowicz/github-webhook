package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookProjectCardEditedChangesNoteBuilder {

    private String from;

    private GitHubWebhookProjectCardEditedChangesNoteBuilder() {}

    public static GitHubWebhookProjectCardEditedChangesNoteBuilder builder() {
        return new GitHubWebhookProjectCardEditedChangesNoteBuilder();
    }

    public static GitHubWebhookProjectCardEditedChangesNoteBuilder builder(final GitHubWebhookProjectCardEditedChangesNote source) {
        return new GitHubWebhookProjectCardEditedChangesNoteBuilder()
                .from(source.from());
    }

    public GitHubWebhookProjectCardEditedChangesNoteBuilder from(final String from) {
        this.from = from;
        return this;
    }

    public GitHubWebhookProjectCardEditedChangesNote build() {
        return new GitHubWebhookProjectCardEditedChangesNote(from);
    }
}
