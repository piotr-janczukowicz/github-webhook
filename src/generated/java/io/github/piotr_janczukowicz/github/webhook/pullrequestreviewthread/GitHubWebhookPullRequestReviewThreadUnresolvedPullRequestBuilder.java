package io.github.piotr_janczukowicz.github.webhook.pullrequestreviewthread;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueActiveLockReason;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueAuthorAssociation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookLabel;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookMilestoneState;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestLinks;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestRequestedReviewer;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestStack;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookTeam;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUserWithoutViewType;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Generated
public final class GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestBuilder {

    private GitHubWebhookPullRequestLinks links;
    private GitHubWebhookIssueActiveLockReason activeLockReason;
    private GitHubWebhookUser assignee;
    private List<@Nullable GitHubWebhookUserWithoutViewType> assignees;
    private GitHubWebhookIssueAuthorAssociation authorAssociation;
    private GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestAutoMerge autoMerge;
    private GitHubWebhookSimplePullRequestBase base;
    private String body;
    private Instant closedAt;
    private String commentsUrl;
    private String commitsUrl;
    private Instant createdAt;
    private String diffUrl;
    private boolean draft;
    private GitHubWebhookSimplePullRequestBase head;
    private String htmlUrl;
    private long id;
    private String issueUrl;
    private List<GitHubWebhookLabel> labels;
    private boolean locked;
    private Instant mergedAt;
    private GitHubWebhookMilestone milestone;
    private String nodeId;
    private int number;
    private String patchUrl;
    private List<GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestRequestedReviewer> requestedReviewers;
    private List<GitHubWebhookTeam> requestedTeams;
    private String reviewCommentUrl;
    private String reviewCommentsUrl;
    private GitHubWebhookPullRequestStack stack;
    private GitHubWebhookMilestoneState state;
    private String statusesUrl;
    private String title;
    private Instant updatedAt;
    private String url;
    private GitHubWebhookUser user;

    private GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestBuilder() {}

    public static GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestBuilder builder() {
        return new GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestBuilder();
    }

    public static GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestBuilder builder(final GitHubWebhookPullRequestReviewThreadUnresolvedPullRequest from) {
        return new GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestBuilder()
                .links(from.links())
                .activeLockReason(from.activeLockReason())
                .assignee(from.assignee())
                .assignees(from.assignees())
                .authorAssociation(from.authorAssociation())
                .autoMerge(from.autoMerge())
                .base(from.base())
                .body(from.body())
                .closedAt(from.closedAt())
                .commentsUrl(from.commentsUrl())
                .commitsUrl(from.commitsUrl())
                .createdAt(from.createdAt())
                .diffUrl(from.diffUrl())
                .draft(from.draft())
                .head(from.head())
                .htmlUrl(from.htmlUrl())
                .id(from.id())
                .issueUrl(from.issueUrl())
                .labels(from.labels())
                .locked(from.locked())
                .mergedAt(from.mergedAt())
                .milestone(from.milestone())
                .nodeId(from.nodeId())
                .number(from.number())
                .patchUrl(from.patchUrl())
                .requestedReviewers(from.requestedReviewers())
                .requestedTeams(from.requestedTeams())
                .reviewCommentUrl(from.reviewCommentUrl())
                .reviewCommentsUrl(from.reviewCommentsUrl())
                .stack(from.stack())
                .state(from.state())
                .statusesUrl(from.statusesUrl())
                .title(from.title())
                .updatedAt(from.updatedAt())
                .url(from.url())
                .user(from.user());
    }

    public GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestBuilder links(final GitHubWebhookPullRequestLinks links) {
        this.links = links;
        return this;
    }

    public GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestBuilder activeLockReason(final GitHubWebhookIssueActiveLockReason activeLockReason) {
        this.activeLockReason = activeLockReason;
        return this;
    }

    public GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestBuilder assignee(final GitHubWebhookUser assignee) {
        this.assignee = assignee;
        return this;
    }

    public GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestBuilder assignees(final List<@Nullable GitHubWebhookUserWithoutViewType> assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestBuilder authorAssociation(final GitHubWebhookIssueAuthorAssociation authorAssociation) {
        this.authorAssociation = authorAssociation;
        return this;
    }

    public GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestBuilder autoMerge(final GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestAutoMerge autoMerge) {
        this.autoMerge = autoMerge;
        return this;
    }

    public GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestBuilder base(final GitHubWebhookSimplePullRequestBase base) {
        this.base = base;
        return this;
    }

    public GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestBuilder closedAt(final Instant closedAt) {
        this.closedAt = closedAt;
        return this;
    }

    public GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestBuilder commentsUrl(final String commentsUrl) {
        this.commentsUrl = commentsUrl;
        return this;
    }

    public GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestBuilder commitsUrl(final String commitsUrl) {
        this.commitsUrl = commitsUrl;
        return this;
    }

    public GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestBuilder diffUrl(final String diffUrl) {
        this.diffUrl = diffUrl;
        return this;
    }

    public GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestBuilder draft(final boolean draft) {
        this.draft = draft;
        return this;
    }

    public GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestBuilder head(final GitHubWebhookSimplePullRequestBase head) {
        this.head = head;
        return this;
    }

    public GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestBuilder issueUrl(final String issueUrl) {
        this.issueUrl = issueUrl;
        return this;
    }

    public GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestBuilder labels(final List<GitHubWebhookLabel> labels) {
        this.labels = labels;
        return this;
    }

    public GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestBuilder locked(final boolean locked) {
        this.locked = locked;
        return this;
    }

    public GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestBuilder mergedAt(final Instant mergedAt) {
        this.mergedAt = mergedAt;
        return this;
    }

    public GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestBuilder milestone(final GitHubWebhookMilestone milestone) {
        this.milestone = milestone;
        return this;
    }

    public GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestBuilder patchUrl(final String patchUrl) {
        this.patchUrl = patchUrl;
        return this;
    }

    public GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestBuilder requestedReviewers(final List<GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestRequestedReviewer> requestedReviewers) {
        this.requestedReviewers = requestedReviewers;
        return this;
    }

    public GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestBuilder requestedTeams(final List<GitHubWebhookTeam> requestedTeams) {
        this.requestedTeams = requestedTeams;
        return this;
    }

    public GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestBuilder reviewCommentUrl(final String reviewCommentUrl) {
        this.reviewCommentUrl = reviewCommentUrl;
        return this;
    }

    public GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestBuilder reviewCommentsUrl(final String reviewCommentsUrl) {
        this.reviewCommentsUrl = reviewCommentsUrl;
        return this;
    }

    public GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestBuilder stack(final GitHubWebhookPullRequestStack stack) {
        this.stack = stack;
        return this;
    }

    public GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestBuilder state(final GitHubWebhookMilestoneState state) {
        this.state = state;
        return this;
    }

    public GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestBuilder statusesUrl(final String statusesUrl) {
        this.statusesUrl = statusesUrl;
        return this;
    }

    public GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestBuilder user(final GitHubWebhookUser user) {
        this.user = user;
        return this;
    }

    public GitHubWebhookPullRequestReviewThreadUnresolvedPullRequest build() {
        return new GitHubWebhookPullRequestReviewThreadUnresolvedPullRequest(links, activeLockReason, assignee, assignees, authorAssociation, autoMerge, base, body, closedAt, commentsUrl, commitsUrl, createdAt, diffUrl, draft, head, htmlUrl, id, issueUrl, labels, locked, mergedAt, milestone, nodeId, number, patchUrl, requestedReviewers, requestedTeams, reviewCommentUrl, reviewCommentsUrl, stack, state, statusesUrl, title, updatedAt, url, user);
    }
}
