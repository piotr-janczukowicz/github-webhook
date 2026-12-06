package io.github.piotr_janczukowicz.github.webhook.pullrequestreviewcomment;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueActiveLockReason;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueAssignee;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueAuthorAssociation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookLabel;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookMilestoneState;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestAutoMerge;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestLinks;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestReviewCommentEditedPullRequestRequestedReviewer;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestStack;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookTeam;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUserWithoutViewType;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Generated
public final class GitHubWebhookPullRequestReviewCommentDeletedPullRequestBuilder {

    private GitHubWebhookPullRequestLinks links;
    private GitHubWebhookIssueActiveLockReason activeLockReason;
    private GitHubWebhookUser assignee;
    private List<@Nullable GitHubWebhookUserWithoutViewType> assignees;
    private GitHubWebhookIssueAuthorAssociation authorAssociation;
    private GitHubWebhookPullRequestAutoMerge autoMerge;
    private GitHubWebhookPullRequestReviewCommentEditedPullRequestBase base;
    private String body;
    private Instant closedAt;
    private String commentsUrl;
    private String commitsUrl;
    private Instant createdAt;
    private String diffUrl;
    private Boolean draft;
    private GitHubWebhookPullRequestReviewCommentEditedPullRequestHead head;
    private String htmlUrl;
    private long id;
    private String issueUrl;
    private List<GitHubWebhookLabel> labels;
    private boolean locked;
    private Instant mergedAt;
    private GitHubWebhookPullRequestReviewCommentDeletedPullRequestMilestone milestone;
    private String nodeId;
    private int number;
    private String patchUrl;
    private List<GitHubWebhookPullRequestReviewCommentEditedPullRequestRequestedReviewer> requestedReviewers;
    private List<GitHubWebhookTeam> requestedTeams;
    private String reviewCommentUrl;
    private String reviewCommentsUrl;
    private GitHubWebhookPullRequestStack stack;
    private GitHubWebhookMilestoneState state;
    private String statusesUrl;
    private String title;
    private Instant updatedAt;
    private String url;
    private GitHubWebhookIssueAssignee user;

    private GitHubWebhookPullRequestReviewCommentDeletedPullRequestBuilder() {}

    public static GitHubWebhookPullRequestReviewCommentDeletedPullRequestBuilder builder() {
        return new GitHubWebhookPullRequestReviewCommentDeletedPullRequestBuilder();
    }

    public static GitHubWebhookPullRequestReviewCommentDeletedPullRequestBuilder builder(final GitHubWebhookPullRequestReviewCommentDeletedPullRequest from) {
        return new GitHubWebhookPullRequestReviewCommentDeletedPullRequestBuilder()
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

    public GitHubWebhookPullRequestReviewCommentDeletedPullRequestBuilder links(final GitHubWebhookPullRequestLinks links) {
        this.links = links;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentDeletedPullRequestBuilder activeLockReason(final GitHubWebhookIssueActiveLockReason activeLockReason) {
        this.activeLockReason = activeLockReason;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentDeletedPullRequestBuilder assignee(final GitHubWebhookUser assignee) {
        this.assignee = assignee;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentDeletedPullRequestBuilder assignees(final List<@Nullable GitHubWebhookUserWithoutViewType> assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentDeletedPullRequestBuilder authorAssociation(final GitHubWebhookIssueAuthorAssociation authorAssociation) {
        this.authorAssociation = authorAssociation;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentDeletedPullRequestBuilder autoMerge(final GitHubWebhookPullRequestAutoMerge autoMerge) {
        this.autoMerge = autoMerge;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentDeletedPullRequestBuilder base(final GitHubWebhookPullRequestReviewCommentEditedPullRequestBase base) {
        this.base = base;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentDeletedPullRequestBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentDeletedPullRequestBuilder closedAt(final Instant closedAt) {
        this.closedAt = closedAt;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentDeletedPullRequestBuilder commentsUrl(final String commentsUrl) {
        this.commentsUrl = commentsUrl;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentDeletedPullRequestBuilder commitsUrl(final String commitsUrl) {
        this.commitsUrl = commitsUrl;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentDeletedPullRequestBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentDeletedPullRequestBuilder diffUrl(final String diffUrl) {
        this.diffUrl = diffUrl;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentDeletedPullRequestBuilder draft(final Boolean draft) {
        this.draft = draft;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentDeletedPullRequestBuilder head(final GitHubWebhookPullRequestReviewCommentEditedPullRequestHead head) {
        this.head = head;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentDeletedPullRequestBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentDeletedPullRequestBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentDeletedPullRequestBuilder issueUrl(final String issueUrl) {
        this.issueUrl = issueUrl;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentDeletedPullRequestBuilder labels(final List<GitHubWebhookLabel> labels) {
        this.labels = labels;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentDeletedPullRequestBuilder locked(final boolean locked) {
        this.locked = locked;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentDeletedPullRequestBuilder mergedAt(final Instant mergedAt) {
        this.mergedAt = mergedAt;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentDeletedPullRequestBuilder milestone(final GitHubWebhookPullRequestReviewCommentDeletedPullRequestMilestone milestone) {
        this.milestone = milestone;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentDeletedPullRequestBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentDeletedPullRequestBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentDeletedPullRequestBuilder patchUrl(final String patchUrl) {
        this.patchUrl = patchUrl;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentDeletedPullRequestBuilder requestedReviewers(final List<GitHubWebhookPullRequestReviewCommentEditedPullRequestRequestedReviewer> requestedReviewers) {
        this.requestedReviewers = requestedReviewers;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentDeletedPullRequestBuilder requestedTeams(final List<GitHubWebhookTeam> requestedTeams) {
        this.requestedTeams = requestedTeams;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentDeletedPullRequestBuilder reviewCommentUrl(final String reviewCommentUrl) {
        this.reviewCommentUrl = reviewCommentUrl;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentDeletedPullRequestBuilder reviewCommentsUrl(final String reviewCommentsUrl) {
        this.reviewCommentsUrl = reviewCommentsUrl;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentDeletedPullRequestBuilder stack(final GitHubWebhookPullRequestStack stack) {
        this.stack = stack;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentDeletedPullRequestBuilder state(final GitHubWebhookMilestoneState state) {
        this.state = state;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentDeletedPullRequestBuilder statusesUrl(final String statusesUrl) {
        this.statusesUrl = statusesUrl;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentDeletedPullRequestBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentDeletedPullRequestBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentDeletedPullRequestBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentDeletedPullRequestBuilder user(final GitHubWebhookIssueAssignee user) {
        this.user = user;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentDeletedPullRequest build() {
        return new GitHubWebhookPullRequestReviewCommentDeletedPullRequest(links, activeLockReason, assignee, assignees, authorAssociation, autoMerge, base, body, closedAt, commentsUrl, commitsUrl, createdAt, diffUrl, draft, head, htmlUrl, id, issueUrl, labels, locked, mergedAt, milestone, nodeId, number, patchUrl, requestedReviewers, requestedTeams, reviewCommentUrl, reviewCommentsUrl, stack, state, statusesUrl, title, updatedAt, url, user);
    }
}
