package io.github.piotr_janczukowicz.github.webhook.pullrequestreviewthread;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookReviewComment;
import java.util.List;

@Generated
public final class GitHubWebhookPullRequestReviewThreadUnresolvedThreadBuilder {

    private List<GitHubWebhookReviewComment> comments;
    private String nodeId;

    private GitHubWebhookPullRequestReviewThreadUnresolvedThreadBuilder() {}

    public static GitHubWebhookPullRequestReviewThreadUnresolvedThreadBuilder builder() {
        return new GitHubWebhookPullRequestReviewThreadUnresolvedThreadBuilder();
    }

    public static GitHubWebhookPullRequestReviewThreadUnresolvedThreadBuilder builder(final GitHubWebhookPullRequestReviewThreadUnresolvedThread from) {
        return new GitHubWebhookPullRequestReviewThreadUnresolvedThreadBuilder()
                .comments(from.comments())
                .nodeId(from.nodeId());
    }

    public GitHubWebhookPullRequestReviewThreadUnresolvedThreadBuilder comments(final List<GitHubWebhookReviewComment> comments) {
        this.comments = comments;
        return this;
    }

    public GitHubWebhookPullRequestReviewThreadUnresolvedThreadBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookPullRequestReviewThreadUnresolvedThread build() {
        return new GitHubWebhookPullRequestReviewThreadUnresolvedThread(comments, nodeId);
    }
}
