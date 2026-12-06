package io.github.piotr_janczukowicz.github.webhook.pullrequestreviewthread;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubWebhookPullRequestReviewThreadResolvedThreadBuilder {

    private List<GitHubWebhookPullRequestReviewComment> comments;
    private String nodeId;

    private GitHubWebhookPullRequestReviewThreadResolvedThreadBuilder() {}

    public static GitHubWebhookPullRequestReviewThreadResolvedThreadBuilder builder() {
        return new GitHubWebhookPullRequestReviewThreadResolvedThreadBuilder();
    }

    public static GitHubWebhookPullRequestReviewThreadResolvedThreadBuilder builder(final GitHubWebhookPullRequestReviewThreadResolvedThread from) {
        return new GitHubWebhookPullRequestReviewThreadResolvedThreadBuilder()
                .comments(from.comments())
                .nodeId(from.nodeId());
    }

    public GitHubWebhookPullRequestReviewThreadResolvedThreadBuilder comments(final List<GitHubWebhookPullRequestReviewComment> comments) {
        this.comments = comments;
        return this;
    }

    public GitHubWebhookPullRequestReviewThreadResolvedThreadBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookPullRequestReviewThreadResolvedThread build() {
        return new GitHubWebhookPullRequestReviewThreadResolvedThread(comments, nodeId);
    }
}
