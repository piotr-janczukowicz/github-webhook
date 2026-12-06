package io.github.piotr_janczukowicz.github.webhook.project;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssuesEditedChangesBody;

@Generated
public final class GitHubWebhookProjectEditedChangesBuilder {

    private GitHubWebhookIssuesEditedChangesBody body;
    private GitHubWebhookIssuesEditedChangesBody name;

    private GitHubWebhookProjectEditedChangesBuilder() {}

    public static GitHubWebhookProjectEditedChangesBuilder builder() {
        return new GitHubWebhookProjectEditedChangesBuilder();
    }

    public static GitHubWebhookProjectEditedChangesBuilder builder(final GitHubWebhookProjectEditedChanges from) {
        return new GitHubWebhookProjectEditedChangesBuilder()
                .body(from.body())
                .name(from.name());
    }

    public GitHubWebhookProjectEditedChangesBuilder body(final GitHubWebhookIssuesEditedChangesBody body) {
        this.body = body;
        return this;
    }

    public GitHubWebhookProjectEditedChangesBuilder name(final GitHubWebhookIssuesEditedChangesBody name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookProjectEditedChanges build() {
        return new GitHubWebhookProjectEditedChanges(body, name);
    }
}
