package io.github.piotr_janczukowicz.github.webhook.discussion;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookDiscussionCategoryChangedChangesBuilder {

    private GitHubWebhookDiscussionCategoryChangedChangesCategory category;

    private GitHubWebhookDiscussionCategoryChangedChangesBuilder() {}

    public static GitHubWebhookDiscussionCategoryChangedChangesBuilder builder() {
        return new GitHubWebhookDiscussionCategoryChangedChangesBuilder();
    }

    public static GitHubWebhookDiscussionCategoryChangedChangesBuilder builder(final GitHubWebhookDiscussionCategoryChangedChanges from) {
        return new GitHubWebhookDiscussionCategoryChangedChangesBuilder()
                .category(from.category());
    }

    public GitHubWebhookDiscussionCategoryChangedChangesBuilder category(final GitHubWebhookDiscussionCategoryChangedChangesCategory category) {
        this.category = category;
        return this;
    }

    public GitHubWebhookDiscussionCategoryChangedChanges build() {
        return new GitHubWebhookDiscussionCategoryChangedChanges(category);
    }
}
