package io.github.piotr_janczukowicz.github.webhook.discussion;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDiscussionCategory;

@Generated
public final class GitHubWebhookDiscussionCategoryChangedChangesCategoryBuilder {

    private GitHubWebhookDiscussionCategory from;

    private GitHubWebhookDiscussionCategoryChangedChangesCategoryBuilder() {}

    public static GitHubWebhookDiscussionCategoryChangedChangesCategoryBuilder builder() {
        return new GitHubWebhookDiscussionCategoryChangedChangesCategoryBuilder();
    }

    public static GitHubWebhookDiscussionCategoryChangedChangesCategoryBuilder builder(final GitHubWebhookDiscussionCategoryChangedChangesCategory source) {
        return new GitHubWebhookDiscussionCategoryChangedChangesCategoryBuilder()
                .from(source.from());
    }

    public GitHubWebhookDiscussionCategoryChangedChangesCategoryBuilder from(final GitHubWebhookDiscussionCategory from) {
        this.from = from;
        return this;
    }

    public GitHubWebhookDiscussionCategoryChangedChangesCategory build() {
        return new GitHubWebhookDiscussionCategoryChangedChangesCategory(from);
    }
}
