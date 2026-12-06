package io.github.piotr_janczukowicz.github.webhook.pullrequestreview;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueAuthorAssociation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.time.Instant;

@Generated
public final class GitHubWebhookPullRequestReviewEditedReviewBuilder {

    private GitHubWebhookPullRequestReviewEditedReviewLinks links;
    private GitHubWebhookIssueAuthorAssociation authorAssociation;
    private String body;
    private String commitId;
    private String htmlUrl;
    private long id;
    private String nodeId;
    private String pullRequestUrl;
    private String state;
    private Instant submittedAt;
    private Instant updatedAt;
    private GitHubWebhookUser user;

    private GitHubWebhookPullRequestReviewEditedReviewBuilder() {}

    public static GitHubWebhookPullRequestReviewEditedReviewBuilder builder() {
        return new GitHubWebhookPullRequestReviewEditedReviewBuilder();
    }

    public static GitHubWebhookPullRequestReviewEditedReviewBuilder builder(final GitHubWebhookPullRequestReviewEditedReview from) {
        return new GitHubWebhookPullRequestReviewEditedReviewBuilder()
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

    public GitHubWebhookPullRequestReviewEditedReviewBuilder links(final GitHubWebhookPullRequestReviewEditedReviewLinks links) {
        this.links = links;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedReviewBuilder authorAssociation(final GitHubWebhookIssueAuthorAssociation authorAssociation) {
        this.authorAssociation = authorAssociation;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedReviewBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedReviewBuilder commitId(final String commitId) {
        this.commitId = commitId;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedReviewBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedReviewBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedReviewBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedReviewBuilder pullRequestUrl(final String pullRequestUrl) {
        this.pullRequestUrl = pullRequestUrl;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedReviewBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedReviewBuilder submittedAt(final Instant submittedAt) {
        this.submittedAt = submittedAt;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedReviewBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedReviewBuilder user(final GitHubWebhookUser user) {
        this.user = user;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedReview build() {
        return new GitHubWebhookPullRequestReviewEditedReview(links, authorAssociation, body, commitId, htmlUrl, id, nodeId, pullRequestUrl, state, submittedAt, updatedAt, user);
    }
}
