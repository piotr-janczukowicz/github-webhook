package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubWebhookRepositoryEditedChangesTopicsBuilder {

    private List<String> from;

    private GitHubWebhookRepositoryEditedChangesTopicsBuilder() {}

    public static GitHubWebhookRepositoryEditedChangesTopicsBuilder builder() {
        return new GitHubWebhookRepositoryEditedChangesTopicsBuilder();
    }

    public static GitHubWebhookRepositoryEditedChangesTopicsBuilder builder(final GitHubWebhookRepositoryEditedChangesTopics source) {
        return new GitHubWebhookRepositoryEditedChangesTopicsBuilder()
                .from(source.from());
    }

    public GitHubWebhookRepositoryEditedChangesTopicsBuilder from(final List<String> from) {
        this.from = from;
        return this;
    }

    public GitHubWebhookRepositoryEditedChangesTopics build() {
        return new GitHubWebhookRepositoryEditedChangesTopics(from);
    }
}
