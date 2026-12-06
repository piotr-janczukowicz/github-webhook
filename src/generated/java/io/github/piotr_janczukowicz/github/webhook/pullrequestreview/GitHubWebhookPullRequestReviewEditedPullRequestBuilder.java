package io.github.piotr_janczukowicz.github.webhook.pullrequestreview;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueActiveLockReason;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueAssignee;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueAuthorAssociation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssuesEditedIssueAssignee;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookLabel;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookMilestone;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookMilestoneState;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestAutoMerge;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestLinks;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimplePullRequestRequestedReviewer;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Generated
public final class GitHubWebhookPullRequestReviewEditedPullRequestBuilder {

    private GitHubWebhookPullRequestLinks links;
    private GitHubWebhookIssueActiveLockReason activeLockReason;
    private GitHubWebhookIssueAssignee assignee;
    private List<@Nullable GitHubWebhookIssuesEditedIssueAssignee> assignees;
    private GitHubWebhookIssueAuthorAssociation authorAssociation;
    private GitHubWebhookPullRequestAutoMerge autoMerge;
    private GitHubWebhookPullRequestReviewEditedPullRequestBase base;
    private String body;
    private Instant closedAt;
    private String commentsUrl;
    private String commitsUrl;
    private Instant createdAt;
    private String diffUrl;
    private boolean draft;
    private GitHubWebhookPullRequestReviewEditedPullRequestHead head;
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
    private List<GitHubWebhookSimplePullRequestRequestedReviewer> requestedReviewers;
    private List<GitHubWebhookSimplePullRequestRequestedTeam> requestedTeams;
    private String reviewCommentUrl;
    private String reviewCommentsUrl;
    private GitHubWebhookMilestoneState state;
    private String statusesUrl;
    private String title;
    private Instant updatedAt;
    private String url;
    private GitHubWebhookIssueAssignee user;

    private GitHubWebhookPullRequestReviewEditedPullRequestBuilder() {}

    public static GitHubWebhookPullRequestReviewEditedPullRequestBuilder builder() {
        return new GitHubWebhookPullRequestReviewEditedPullRequestBuilder();
    }

    public static GitHubWebhookPullRequestReviewEditedPullRequestBuilder builder(final GitHubWebhookPullRequestReviewEditedPullRequest from) {
        return new GitHubWebhookPullRequestReviewEditedPullRequestBuilder()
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
                .state(from.state())
                .statusesUrl(from.statusesUrl())
                .title(from.title())
                .updatedAt(from.updatedAt())
                .url(from.url())
                .user(from.user());
    }

    public GitHubWebhookPullRequestReviewEditedPullRequestBuilder links(final GitHubWebhookPullRequestLinks links) {
        this.links = links;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedPullRequestBuilder activeLockReason(final GitHubWebhookIssueActiveLockReason activeLockReason) {
        this.activeLockReason = activeLockReason;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedPullRequestBuilder assignee(final GitHubWebhookIssueAssignee assignee) {
        this.assignee = assignee;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedPullRequestBuilder assignees(final List<@Nullable GitHubWebhookIssuesEditedIssueAssignee> assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedPullRequestBuilder authorAssociation(final GitHubWebhookIssueAuthorAssociation authorAssociation) {
        this.authorAssociation = authorAssociation;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedPullRequestBuilder autoMerge(final GitHubWebhookPullRequestAutoMerge autoMerge) {
        this.autoMerge = autoMerge;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedPullRequestBuilder base(final GitHubWebhookPullRequestReviewEditedPullRequestBase base) {
        this.base = base;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedPullRequestBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedPullRequestBuilder closedAt(final Instant closedAt) {
        this.closedAt = closedAt;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedPullRequestBuilder commentsUrl(final String commentsUrl) {
        this.commentsUrl = commentsUrl;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedPullRequestBuilder commitsUrl(final String commitsUrl) {
        this.commitsUrl = commitsUrl;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedPullRequestBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedPullRequestBuilder diffUrl(final String diffUrl) {
        this.diffUrl = diffUrl;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedPullRequestBuilder draft(final boolean draft) {
        this.draft = draft;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedPullRequestBuilder head(final GitHubWebhookPullRequestReviewEditedPullRequestHead head) {
        this.head = head;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedPullRequestBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedPullRequestBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedPullRequestBuilder issueUrl(final String issueUrl) {
        this.issueUrl = issueUrl;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedPullRequestBuilder labels(final List<GitHubWebhookLabel> labels) {
        this.labels = labels;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedPullRequestBuilder locked(final boolean locked) {
        this.locked = locked;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedPullRequestBuilder mergedAt(final Instant mergedAt) {
        this.mergedAt = mergedAt;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedPullRequestBuilder milestone(final GitHubWebhookMilestone milestone) {
        this.milestone = milestone;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedPullRequestBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedPullRequestBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedPullRequestBuilder patchUrl(final String patchUrl) {
        this.patchUrl = patchUrl;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedPullRequestBuilder requestedReviewers(final List<GitHubWebhookSimplePullRequestRequestedReviewer> requestedReviewers) {
        this.requestedReviewers = requestedReviewers;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedPullRequestBuilder requestedTeams(final List<GitHubWebhookSimplePullRequestRequestedTeam> requestedTeams) {
        this.requestedTeams = requestedTeams;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedPullRequestBuilder reviewCommentUrl(final String reviewCommentUrl) {
        this.reviewCommentUrl = reviewCommentUrl;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedPullRequestBuilder reviewCommentsUrl(final String reviewCommentsUrl) {
        this.reviewCommentsUrl = reviewCommentsUrl;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedPullRequestBuilder state(final GitHubWebhookMilestoneState state) {
        this.state = state;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedPullRequestBuilder statusesUrl(final String statusesUrl) {
        this.statusesUrl = statusesUrl;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedPullRequestBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedPullRequestBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedPullRequestBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedPullRequestBuilder user(final GitHubWebhookIssueAssignee user) {
        this.user = user;
        return this;
    }

    public GitHubWebhookPullRequestReviewEditedPullRequest build() {
        return new GitHubWebhookPullRequestReviewEditedPullRequest(links, activeLockReason, assignee, assignees, authorAssociation, autoMerge, base, body, closedAt, commentsUrl, commitsUrl, createdAt, diffUrl, draft, head, htmlUrl, id, issueUrl, labels, locked, mergedAt, milestone, nodeId, number, patchUrl, requestedReviewers, requestedTeams, reviewCommentUrl, reviewCommentsUrl, state, statusesUrl, title, updatedAt, url, user);
    }
}
