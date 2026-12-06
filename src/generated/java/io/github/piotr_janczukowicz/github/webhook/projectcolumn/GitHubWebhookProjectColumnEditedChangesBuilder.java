package io.github.piotr_janczukowicz.github.webhook.projectcolumn;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssuesEditedChangesBody;

@Generated
public final class GitHubWebhookProjectColumnEditedChangesBuilder {

    private GitHubWebhookIssuesEditedChangesBody name;

    private GitHubWebhookProjectColumnEditedChangesBuilder() {}

    public static GitHubWebhookProjectColumnEditedChangesBuilder builder() {
        return new GitHubWebhookProjectColumnEditedChangesBuilder();
    }

    public static GitHubWebhookProjectColumnEditedChangesBuilder builder(final GitHubWebhookProjectColumnEditedChanges from) {
        return new GitHubWebhookProjectColumnEditedChangesBuilder()
                .name(from.name());
    }

    public GitHubWebhookProjectColumnEditedChangesBuilder name(final GitHubWebhookIssuesEditedChangesBody name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookProjectColumnEditedChanges build() {
        return new GitHubWebhookProjectColumnEditedChanges(name);
    }
}
