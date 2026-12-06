package io.github.piotr_janczukowicz.github.webhook.pullrequestreview;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueAssignee;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueAuthorAssociation;
import java.time.Instant;

@Generated
public final class GitHubWebhookPullRequestReviewDismissedReviewBuilder {

    private GitHubWebhookPullRequestReviewEditedReviewLinks links;
    private GitHubWebhookIssueAuthorAssociation authorAssociation;
    private String body;
    private String commitId;
    private String htmlUrl;
    private long id;
    private String nodeId;
    private String pullRequestUrl;
    private GitHubWebhookPullRequestReviewDismissedReviewState state;
    private Instant submittedAt;
    private Instant updatedAt;
    private GitHubWebhookIssueAssignee user;

    private GitHubWebhookPullRequestReviewDismissedReviewBuilder() {}

    public static GitHubWebhookPullRequestReviewDismissedReviewBuilder builder() {
        return new GitHubWebhookPullRequestReviewDismissedReviewBuilder();
    }

    public static GitHubWebhookPullRequestReviewDismissedReviewBuilder builder(final GitHubWebhookPullRequestReviewDismissedReview from) {
        return new GitHubWebhookPullRequestReviewDismissedReviewBuilder()
                .links(from.links())
                .authorAssociation(from.authorAssociation())
                .body(from.body())
                .commitId(from.commitId())
                .htmlUrl(from.htmlUrl())
                .id(from.id())
                .nodeId(from.nodeId())
                .pullRequestUrl(from.pullRequestUrl())
                .state(from.state())
                .submittedAt(from.submittedAt())
                .updatedAt(from.updatedAt())
                .user(from.user());
    }

    public GitHubWebhookPullRequestReviewDismissedReviewBuilder links(final GitHubWebhookPullRequestReviewEditedReviewLinks links) {
        this.links = links;
        return this;
    }

    public GitHubWebhookPullRequestReviewDismissedReviewBuilder authorAssociation(final GitHubWebhookIssueAuthorAssociation authorAssociation) {
        this.authorAssociation = authorAssociation;
        return this;
    }

    public GitHubWebhookPullRequestReviewDismissedReviewBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubWebhookPullRequestReviewDismissedReviewBuilder commitId(final String commitId) {
        this.commitId = commitId;
        return this;
    }

    public GitHubWebhookPullRequestReviewDismissedReviewBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookPullRequestReviewDismissedReviewBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookPullRequestReviewDismissedReviewBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookPullRequestReviewDismissedReviewBuilder pullRequestUrl(final String pullRequestUrl) {
        this.pullRequestUrl = pullRequestUrl;
        return this;
    }

    public GitHubWebhookPullRequestReviewDismissedReviewBuilder state(final GitHubWebhookPullRequestReviewDismissedReviewState state) {
        this.state = state;
        return this;
    }

    public GitHubWebhookPullRequestReviewDismissedReviewBuilder submittedAt(final Instant submittedAt) {
        this.submittedAt = submittedAt;
        return this;
    }

    public GitHubWebhookPullRequestReviewDismissedReviewBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookPullRequestReviewDismissedReviewBuilder user(final GitHubWebhookIssueAssignee user) {
        this.user = user;
        return this;
    }

    public GitHubWebhookPullRequestReviewDismissedReview build() {
        return new GitHubWebhookPullRequestReviewDismissedReview(links, authorAssociation, body, commitId, htmlUrl, id, nodeId, pullRequestUrl, state, submittedAt, updatedAt, user);
    }
}
