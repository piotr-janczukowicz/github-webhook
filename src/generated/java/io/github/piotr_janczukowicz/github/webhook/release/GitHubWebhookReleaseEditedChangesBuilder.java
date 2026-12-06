package io.github.piotr_janczukowicz.github.webhook.release;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssuesEditedChangesBody;

@Generated
public final class GitHubWebhookReleaseEditedChangesBuilder {

    private GitHubWebhookIssuesEditedChangesBody body;
    private GitHubWebhookIssuesEditedChangesBody name;
    private GitHubWebhookIssuesEditedChangesBody tagName;
    private GitHubWebhookReleaseEditedChangesMakeLatest makeLatest;

    private GitHubWebhookReleaseEditedChangesBuilder() {}

    public static GitHubWebhookReleaseEditedChangesBuilder builder() {
        return new GitHubWebhookReleaseEditedChangesBuilder();
    }

    public static GitHubWebhookReleaseEditedChangesBuilder builder(final GitHubWebhookReleaseEditedChanges from) {
        return new GitHubWebhookReleaseEditedChangesBuilder()
                .body(from.body())
                .name(from.name())
                .tagName(from.tagName())
                .makeLatest(from.makeLatest());
    }

    public GitHubWebhookReleaseEditedChangesBuilder body(final GitHubWebhookIssuesEditedChangesBody body) {
        this.body = body;
        return this;
    }

    public GitHubWebhookReleaseEditedChangesBuilder name(final GitHubWebhookIssuesEditedChangesBody name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookReleaseEditedChangesBuilder tagName(final GitHubWebhookIssuesEditedChangesBody tagName) {
        this.tagName = tagName;
        return this;
    }

    public GitHubWebhookReleaseEditedChangesBuilder makeLatest(final GitHubWebhookReleaseEditedChangesMakeLatest makeLatest) {
        this.makeLatest = makeLatest;
        return this;
    }

    public GitHubWebhookReleaseEditedChanges build() {
        return new GitHubWebhookReleaseEditedChanges(body, name, tagName, makeLatest);
    }
}
