package io.github.piotr_janczukowicz.github.webhook.projectcard;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssuesEditedChangesBody;

@Generated
public final class GitHubWebhookProjectCardConvertedChangesBuilder {

    private GitHubWebhookIssuesEditedChangesBody note;

    private GitHubWebhookProjectCardConvertedChangesBuilder() {}

    public static GitHubWebhookProjectCardConvertedChangesBuilder builder() {
        return new GitHubWebhookProjectCardConvertedChangesBuilder();
    }

    public static GitHubWebhookProjectCardConvertedChangesBuilder builder(final GitHubWebhookProjectCardConvertedChanges from) {
        return new GitHubWebhookProjectCardConvertedChangesBuilder()
                .note(from.note());
    }

    public GitHubWebhookProjectCardConvertedChangesBuilder note(final GitHubWebhookIssuesEditedChangesBody note) {
        this.note = note;
        return this;
    }

    public GitHubWebhookProjectCardConvertedChanges build() {
        return new GitHubWebhookProjectCardConvertedChanges(note);
    }
}
