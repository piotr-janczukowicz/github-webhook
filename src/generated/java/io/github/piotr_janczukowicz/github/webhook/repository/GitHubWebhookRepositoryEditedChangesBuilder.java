package io.github.piotr_janczukowicz.github.webhook.repository;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssuesEditedChangesBody;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookProjectCardEditedChangesNote;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRepositoryEditedChangesTopics;

@Generated
public final class GitHubWebhookRepositoryEditedChangesBuilder {

    private GitHubWebhookIssuesEditedChangesBody defaultBranch;
    private GitHubWebhookProjectCardEditedChangesNote description;
    private GitHubWebhookProjectCardEditedChangesNote homepage;
    private GitHubWebhookRepositoryEditedChangesTopics topics;

    private GitHubWebhookRepositoryEditedChangesBuilder() {}

    public static GitHubWebhookRepositoryEditedChangesBuilder builder() {
        return new GitHubWebhookRepositoryEditedChangesBuilder();
    }

    public static GitHubWebhookRepositoryEditedChangesBuilder builder(final GitHubWebhookRepositoryEditedChanges from) {
        return new GitHubWebhookRepositoryEditedChangesBuilder()
                .defaultBranch(from.defaultBranch())
                .description(from.description())
                .homepage(from.homepage())
                .topics(from.topics());
    }

    public GitHubWebhookRepositoryEditedChangesBuilder defaultBranch(final GitHubWebhookIssuesEditedChangesBody defaultBranch) {
        this.defaultBranch = defaultBranch;
        return this;
    }

    public GitHubWebhookRepositoryEditedChangesBuilder description(final GitHubWebhookProjectCardEditedChangesNote description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookRepositoryEditedChangesBuilder homepage(final GitHubWebhookProjectCardEditedChangesNote homepage) {
        this.homepage = homepage;
        return this;
    }

    public GitHubWebhookRepositoryEditedChangesBuilder topics(final GitHubWebhookRepositoryEditedChangesTopics topics) {
        this.topics = topics;
        return this;
    }

    public GitHubWebhookRepositoryEditedChanges build() {
        return new GitHubWebhookRepositoryEditedChanges(defaultBranch, description, homepage, topics);
    }
}
