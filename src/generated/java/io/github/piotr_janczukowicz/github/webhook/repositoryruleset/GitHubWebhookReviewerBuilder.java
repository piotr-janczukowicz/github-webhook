package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookReviewerBuilder {

    private long id;
    private GitHubWebhookReviewerType type;

    private GitHubWebhookReviewerBuilder() {}

    public static GitHubWebhookReviewerBuilder builder() {
        return new GitHubWebhookReviewerBuilder();
    }

    public static GitHubWebhookReviewerBuilder builder(final GitHubWebhookReviewer from) {
        return new GitHubWebhookReviewerBuilder()
                .id(from.id())
                .type(from.type());
    }

    public GitHubWebhookReviewerBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookReviewerBuilder type(final GitHubWebhookReviewerType type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookReviewer build() {
        return new GitHubWebhookReviewer(id, type);
    }
}
