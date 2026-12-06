package io.github.piotr_janczukowicz.github.webhook.pullrequest;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueActiveLockReason;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueAssignee;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueAuthorAssociation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookLabel;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookMilestoneState;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestAutoMerge;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestLinks;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestLockedPullRequestRequestedReviewer;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestStack;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookTeam;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUserWithoutViewType;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Generated
public final class GitHubWebhookPullRequestAutoMergeDisabledPullRequestBuilder {

    private GitHubWebhookPullRequestLinks links;
    private GitHubWebhookIssueActiveLockReason activeLockReason;
    private Integer additions;
    private GitHubWebhookUser assignee;
    private List<@Nullable GitHubWebhookUserWithoutViewType> assignees;
    private GitHubWebhookIssueAuthorAssociation authorAssociation;
    private GitHubWebhookPullRequestAutoMerge autoMerge;
    private GitHubWebhookPullRequestLockedPullRequestBase base;
    private String body;
    private Integer changedFiles;
    private Instant closedAt;
    private Integer comments;
    private String commentsUrl;
    private Integer commits;
    private String commitsUrl;
    private Instant createdAt;
    private Integer deletions;
    private String diffUrl;
    private boolean draft;
    private GitHubWebhookPullRequestLockedPullRequestBase head;
    private String htmlUrl;
    private long id;
    private String issueUrl;
    private List<GitHubWebhookLabel> labels;
    private boolean locked;
    private Boolean maintainerCanModify;
    private Boolean mergeable;
    private String mergeableState;
    private Boolean merged;
    private Instant mergedAt;
    private GitHubWebhookUser mergedBy;
    private GitHubWebhookPullRequestLockedPullRequestMilestone milestone;
    private String nodeId;
    private int number;
    private String patchUrl;
    private Boolean rebaseable;
    private List<GitHubWebhookPullRequestLockedPullRequestRequestedReviewer> requestedReviewers;
    private List<GitHubWebhookTeam> requestedTeams;
    private String reviewCommentUrl;
    private Integer reviewComments;
    private String reviewCommentsUrl;
    private GitHubWebhookPullRequestStack stack;
    private GitHubWebhookMilestoneState state;
    private String statusesUrl;
    private String title;
    private Instant updatedAt;
    private String url;
    private GitHubWebhookIssueAssignee user;

    private GitHubWebhookPullRequestAutoMergeDisabledPullRequestBuilder() {}

    public static GitHubWebhookPullRequestAutoMergeDisabledPullRequestBuilder builder() {
        return new GitHubWebhookPullRequestAutoMergeDisabledPullRequestBuilder();
    }

    public static GitHubWebhookPullRequestAutoMergeDisabledPullRequestBuilder builder(final GitHubWebhookPullRequestAutoMergeDisabledPullRequest from) {
        return new GitHubWebhookPullRequestAutoMergeDisabledPullRequestBuilder()
                .links(from.links())
                .activeLockReason(from.activeLockReason())
                .additions(from.additions())
                .assignee(from.assignee())
                .assignees(from.assignees())
                .authorAssociation(from.authorAssociation())
                .autoMerge(from.autoMerge())
                .base(from.base())
                .body(from.body())
                .changedFiles(from.changedFiles())
                .closedAt(from.closedAt())
                .comments(from.comments())
                .commentsUrl(from.commentsUrl())
                .commits(from.commits())
                .commitsUrl(from.commitsUrl())
                .createdAt(from.createdAt())
                .deletions(from.deletions())
                .diffUrl(from.diffUrl())
                .draft(from.draft())
                .head(from.head())
                .htmlUrl(from.htmlUrl())
                .id(from.id())
                .issueUrl(from.issueUrl())
                .labels(from.labels())
                .locked(from.locked())
                .maintainerCanModify(from.maintainerCanModify())
                .mergeable(from.mergeable())
                .mergeableState(from.mergeableState())
                .merged(from.merged())
                .mergedAt(from.mergedAt())
                .mergedBy(from.mergedBy())
                .milestone(from.milestone())
                .nodeId(from.nodeId())
                .number(from.number())
                .patchUrl(from.patchUrl())
                .rebaseable(from.rebaseable())
                .requestedReviewers(from.requestedReviewers())
                .requestedTeams(from.requestedTeams())
                .reviewCommentUrl(from.reviewCommentUrl())
                .reviewComments(from.reviewComments())
                .reviewCommentsUrl(from.reviewCommentsUrl())
                .stack(from.stack())
                .state(from.state())
                .statusesUrl(from.statusesUrl())
                .title(from.title())
                .updatedAt(from.updatedAt())
                .url(from.url())
                .user(from.user());
    }

    public GitHubWebhookPullRequestAutoMergeDisabledPullRequestBuilder links(final GitHubWebhookPullRequestLinks links) {
        this.links = links;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeDisabledPullRequestBuilder activeLockReason(final GitHubWebhookIssueActiveLockReason activeLockReason) {
        this.activeLockReason = activeLockReason;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeDisabledPullRequestBuilder additions(final Integer additions) {
        this.additions = additions;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeDisabledPullRequestBuilder assignee(final GitHubWebhookUser assignee) {
        this.assignee = assignee;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeDisabledPullRequestBuilder assignees(final List<@Nullable GitHubWebhookUserWithoutViewType> assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeDisabledPullRequestBuilder authorAssociation(final GitHubWebhookIssueAuthorAssociation authorAssociation) {
        this.authorAssociation = authorAssociation;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeDisabledPullRequestBuilder autoMerge(final GitHubWebhookPullRequestAutoMerge autoMerge) {
        this.autoMerge = autoMerge;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeDisabledPullRequestBuilder base(final GitHubWebhookPullRequestLockedPullRequestBase base) {
        this.base = base;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeDisabledPullRequestBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeDisabledPullRequestBuilder changedFiles(final Integer changedFiles) {
        this.changedFiles = changedFiles;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeDisabledPullRequestBuilder closedAt(final Instant closedAt) {
        this.closedAt = closedAt;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeDisabledPullRequestBuilder comments(final Integer comments) {
        this.comments = comments;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeDisabledPullRequestBuilder commentsUrl(final String commentsUrl) {
        this.commentsUrl = commentsUrl;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeDisabledPullRequestBuilder commits(final Integer commits) {
        this.commits = commits;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeDisabledPullRequestBuilder commitsUrl(final String commitsUrl) {
        this.commitsUrl = commitsUrl;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeDisabledPullRequestBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeDisabledPullRequestBuilder deletions(final Integer deletions) {
        this.deletions = deletions;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeDisabledPullRequestBuilder diffUrl(final String diffUrl) {
        this.diffUrl = diffUrl;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeDisabledPullRequestBuilder draft(final boolean draft) {
        this.draft = draft;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeDisabledPullRequestBuilder head(final GitHubWebhookPullRequestLockedPullRequestBase head) {
        this.head = head;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeDisabledPullRequestBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeDisabledPullRequestBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeDisabledPullRequestBuilder issueUrl(final String issueUrl) {
        this.issueUrl = issueUrl;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeDisabledPullRequestBuilder labels(final List<GitHubWebhookLabel> labels) {
        this.labels = labels;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeDisabledPullRequestBuilder locked(final boolean locked) {
        this.locked = locked;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeDisabledPullRequestBuilder maintainerCanModify(final Boolean maintainerCanModify) {
        this.maintainerCanModify = maintainerCanModify;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeDisabledPullRequestBuilder mergeable(final Boolean mergeable) {
        this.mergeable = mergeable;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeDisabledPullRequestBuilder mergeableState(final String mergeableState) {
        this.mergeableState = mergeableState;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeDisabledPullRequestBuilder merged(final Boolean merged) {
        this.merged = merged;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeDisabledPullRequestBuilder mergedAt(final Instant mergedAt) {
        this.mergedAt = mergedAt;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeDisabledPullRequestBuilder mergedBy(final GitHubWebhookUser mergedBy) {
        this.mergedBy = mergedBy;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeDisabledPullRequestBuilder milestone(final GitHubWebhookPullRequestLockedPullRequestMilestone milestone) {
        this.milestone = milestone;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeDisabledPullRequestBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeDisabledPullRequestBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeDisabledPullRequestBuilder patchUrl(final String patchUrl) {
        this.patchUrl = patchUrl;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeDisabledPullRequestBuilder rebaseable(final Boolean rebaseable) {
        this.rebaseable = rebaseable;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeDisabledPullRequestBuilder requestedReviewers(final List<GitHubWebhookPullRequestLockedPullRequestRequestedReviewer> requestedReviewers) {
        this.requestedReviewers = requestedReviewers;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeDisabledPullRequestBuilder requestedTeams(final List<GitHubWebhookTeam> requestedTeams) {
        this.requestedTeams = requestedTeams;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeDisabledPullRequestBuilder reviewCommentUrl(final String reviewCommentUrl) {
        this.reviewCommentUrl = reviewCommentUrl;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeDisabledPullRequestBuilder reviewComments(final Integer reviewComments) {
        this.reviewComments = reviewComments;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeDisabledPullRequestBuilder reviewCommentsUrl(final String reviewCommentsUrl) {
        this.reviewCommentsUrl = reviewCommentsUrl;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeDisabledPullRequestBuilder stack(final GitHubWebhookPullRequestStack stack) {
        this.stack = stack;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeDisabledPullRequestBuilder state(final GitHubWebhookMilestoneState state) {
        this.state = state;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeDisabledPullRequestBuilder statusesUrl(final String statusesUrl) {
        this.statusesUrl = statusesUrl;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeDisabledPullRequestBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeDisabledPullRequestBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeDisabledPullRequestBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeDisabledPullRequestBuilder user(final GitHubWebhookIssueAssignee user) {
        this.user = user;
        return this;
    }

    public GitHubWebhookPullRequestAutoMergeDisabledPullRequest build() {
        return new GitHubWebhookPullRequestAutoMergeDisabledPullRequest(links, activeLockReason, additions, assignee, assignees, authorAssociation, autoMerge, base, body, changedFiles, closedAt, comments, commentsUrl, commits, commitsUrl, createdAt, deletions, diffUrl, draft, head, htmlUrl, id, issueUrl, labels, locked, maintainerCanModify, mergeable, mergeableState, merged, mergedAt, mergedBy, milestone, nodeId, number, patchUrl, rebaseable, requestedReviewers, requestedTeams, reviewCommentUrl, reviewComments, reviewCommentsUrl, stack, state, statusesUrl, title, updatedAt, url, user);
    }
}
