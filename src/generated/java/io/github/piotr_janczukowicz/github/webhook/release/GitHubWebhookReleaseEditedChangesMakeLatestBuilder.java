package io.github.piotr_janczukowicz.github.webhook.release;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookReleaseEditedChangesMakeLatestBuilder {

    private boolean to;

    private GitHubWebhookReleaseEditedChangesMakeLatestBuilder() {}

    public static GitHubWebhookReleaseEditedChangesMakeLatestBuilder builder() {
        return new GitHubWebhookReleaseEditedChangesMakeLatestBuilder();
    }

    public static GitHubWebhookReleaseEditedChangesMakeLatestBuilder builder(final GitHubWebhookReleaseEditedChangesMakeLatest from) {
        return new GitHubWebhookReleaseEditedChangesMakeLatestBuilder()
                .to(from.to());
    }

    public GitHubWebhookReleaseEditedChangesMakeLatestBuilder to(final boolean to) {
        this.to = to;
        return this;
    }

    public GitHubWebhookReleaseEditedChangesMakeLatest build() {
        return new GitHubWebhookReleaseEditedChangesMakeLatest(to);
    }
}
