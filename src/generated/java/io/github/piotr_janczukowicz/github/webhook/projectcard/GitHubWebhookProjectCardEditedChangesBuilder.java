package io.github.piotr_janczukowicz.github.webhook.projectcard;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookProjectCardEditedChangesNote;

@Generated
public final class GitHubWebhookProjectCardEditedChangesBuilder {

    private GitHubWebhookProjectCardEditedChangesNote note;

    private GitHubWebhookProjectCardEditedChangesBuilder() {}

    public static GitHubWebhookProjectCardEditedChangesBuilder builder() {
        return new GitHubWebhookProjectCardEditedChangesBuilder();
    }

    public static GitHubWebhookProjectCardEditedChangesBuilder builder(final GitHubWebhookProjectCardEditedChanges from) {
        return new GitHubWebhookProjectCardEditedChangesBuilder()
                .note(from.note());
    }

    public GitHubWebhookProjectCardEditedChangesBuilder note(final GitHubWebhookProjectCardEditedChangesNote note) {
        this.note = note;
        return this;
    }

    public GitHubWebhookProjectCardEditedChanges build() {
        return new GitHubWebhookProjectCardEditedChanges(note);
    }
}
