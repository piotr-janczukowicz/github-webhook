package io.github.piotr_janczukowicz.github.webhook.pullrequest;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueActiveLockReason;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueAssignee;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueAuthorAssociation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookLabel;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookMilestone;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookMilestoneState;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestAutoMerge;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestLinks;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestLockedPullRequestRequestedReviewer;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestStack;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookTeam;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Generated
public final class GitHubWebhookPullRequestAssignedPullRequestBuilder {

    private GitHubWebhookPullRequestLinks links;
    private GitHubWebhookIssueActiveLockReason activeLockReason;
    private Integer additions;
    private GitHubWebhookIssueAssignee assignee;
    private List<@Nullable GitHubWebhookIssueAssignee> assignees;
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
    private GitHubWebhookPullRequestLockedPullRequestHead head;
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
    private GitHubWebhookMilestone milestone;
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

    private GitHubWebhookPullRequestAssignedPullRequestBuilder() {}

    public static GitHubWebhookPullRequestAssignedPullRequestBuilder builder() {
        return new GitHubWebhookPullRequestAssignedPullRequestBuilder();
    }

    public static GitHubWebhookPullRequestAssignedPullRequestBuilder builder(final GitHubWebhookPullRequestAssignedPullRequest from) {
        return new GitHubWebhookPullRequestAssignedPullRequestBuilder()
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

    public GitHubWebhookPullRequestAssignedPullRequestBuilder links(final GitHubWebhookPullRequestLinks links) {
        this.links = links;
        return this;
    }

    public GitHubWebhookPullRequestAssignedPullRequestBuilder activeLockReason(final GitHubWebhookIssueActiveLockReason activeLockReason) {
        this.activeLockReason = activeLockReason;
        return this;
    }

    public GitHubWebhookPullRequestAssignedPullRequestBuilder additions(final Integer additions) {
        this.additions = additions;
        return this;
    }

    public GitHubWebhookPullRequestAssignedPullRequestBuilder assignee(final GitHubWebhookIssueAssignee assignee) {
        this.assignee = assignee;
        return this;
    }

    public GitHubWebhookPullRequestAssignedPullRequestBuilder assignees(final List<@Nullable GitHubWebhookIssueAssignee> assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitHubWebhookPullRequestAssignedPullRequestBuilder authorAssociation(final GitHubWebhookIssueAuthorAssociation authorAssociation) {
        this.authorAssociation = authorAssociation;
        return this;
    }

    public GitHubWebhookPullRequestAssignedPullRequestBuilder autoMerge(final GitHubWebhookPullRequestAutoMerge autoMerge) {
        this.autoMerge = autoMerge;
        return this;
    }

    public GitHubWebhookPullRequestAssignedPullRequestBuilder base(final GitHubWebhookPullRequestLockedPullRequestBase base) {
        this.base = base;
        return this;
    }

    public GitHubWebhookPullRequestAssignedPullRequestBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubWebhookPullRequestAssignedPullRequestBuilder changedFiles(final Integer changedFiles) {
        this.changedFiles = changedFiles;
        return this;
    }

    public GitHubWebhookPullRequestAssignedPullRequestBuilder closedAt(final Instant closedAt) {
        this.closedAt = closedAt;
        return this;
    }

    public GitHubWebhookPullRequestAssignedPullRequestBuilder comments(final Integer comments) {
        this.comments = comments;
        return this;
    }

    public GitHubWebhookPullRequestAssignedPullRequestBuilder commentsUrl(final String commentsUrl) {
        this.commentsUrl = commentsUrl;
        return this;
    }

    public GitHubWebhookPullRequestAssignedPullRequestBuilder commits(final Integer commits) {
        this.commits = commits;
        return this;
    }

    public GitHubWebhookPullRequestAssignedPullRequestBuilder commitsUrl(final String commitsUrl) {
        this.commitsUrl = commitsUrl;
        return this;
    }

    public GitHubWebhookPullRequestAssignedPullRequestBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookPullRequestAssignedPullRequestBuilder deletions(final Integer deletions) {
        this.deletions = deletions;
        return this;
    }

    public GitHubWebhookPullRequestAssignedPullRequestBuilder diffUrl(final String diffUrl) {
        this.diffUrl = diffUrl;
        return this;
    }

    public GitHubWebhookPullRequestAssignedPullRequestBuilder draft(final boolean draft) {
        this.draft = draft;
        return this;
    }

    public GitHubWebhookPullRequestAssignedPullRequestBuilder head(final GitHubWebhookPullRequestLockedPullRequestHead head) {
        this.head = head;
        return this;
    }

    public GitHubWebhookPullRequestAssignedPullRequestBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookPullRequestAssignedPullRequestBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookPullRequestAssignedPullRequestBuilder issueUrl(final String issueUrl) {
        this.issueUrl = issueUrl;
        return this;
    }

    public GitHubWebhookPullRequestAssignedPullRequestBuilder labels(final List<GitHubWebhookLabel> labels) {
        this.labels = labels;
        return this;
    }

    public GitHubWebhookPullRequestAssignedPullRequestBuilder locked(final boolean locked) {
        this.locked = locked;
        return this;
    }

    public GitHubWebhookPullRequestAssignedPullRequestBuilder maintainerCanModify(final Boolean maintainerCanModify) {
        this.maintainerCanModify = maintainerCanModify;
        return this;
    }

    public GitHubWebhookPullRequestAssignedPullRequestBuilder mergeable(final Boolean mergeable) {
        this.mergeable = mergeable;
        return this;
    }

    public GitHubWebhookPullRequestAssignedPullRequestBuilder mergeableState(final String mergeableState) {
        this.mergeableState = mergeableState;
        return this;
    }

    public GitHubWebhookPullRequestAssignedPullRequestBuilder merged(final Boolean merged) {
        this.merged = merged;
        return this;
    }

    public GitHubWebhookPullRequestAssignedPullRequestBuilder mergedAt(final Instant mergedAt) {
        this.mergedAt = mergedAt;
        return this;
    }

    public GitHubWebhookPullRequestAssignedPullRequestBuilder mergedBy(final GitHubWebhookUser mergedBy) {
        this.mergedBy = mergedBy;
        return this;
    }

    public GitHubWebhookPullRequestAssignedPullRequestBuilder milestone(final GitHubWebhookMilestone milestone) {
        this.milestone = milestone;
        return this;
    }

    public GitHubWebhookPullRequestAssignedPullRequestBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookPullRequestAssignedPullRequestBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubWebhookPullRequestAssignedPullRequestBuilder patchUrl(final String patchUrl) {
        this.patchUrl = patchUrl;
        return this;
    }

    public GitHubWebhookPullRequestAssignedPullRequestBuilder rebaseable(final Boolean rebaseable) {
        this.rebaseable = rebaseable;
        return this;
    }

    public GitHubWebhookPullRequestAssignedPullRequestBuilder requestedReviewers(final List<GitHubWebhookPullRequestLockedPullRequestRequestedReviewer> requestedReviewers) {
        this.requestedReviewers = requestedReviewers;
        return this;
    }

    public GitHubWebhookPullRequestAssignedPullRequestBuilder requestedTeams(final List<GitHubWebhookTeam> requestedTeams) {
        this.requestedTeams = requestedTeams;
        return this;
    }

    public GitHubWebhookPullRequestAssignedPullRequestBuilder reviewCommentUrl(final String reviewCommentUrl) {
        this.reviewCommentUrl = reviewCommentUrl;
        return this;
    }

    public GitHubWebhookPullRequestAssignedPullRequestBuilder reviewComments(final Integer reviewComments) {
        this.reviewComments = reviewComments;
        return this;
    }

    public GitHubWebhookPullRequestAssignedPullRequestBuilder reviewCommentsUrl(final String reviewCommentsUrl) {
        this.reviewCommentsUrl = reviewCommentsUrl;
        return this;
    }

    public GitHubWebhookPullRequestAssignedPullRequestBuilder stack(final GitHubWebhookPullRequestStack stack) {
        this.stack = stack;
        return this;
    }

    public GitHubWebhookPullRequestAssignedPullRequestBuilder state(final GitHubWebhookMilestoneState state) {
        this.state = state;
        return this;
    }

    public GitHubWebhookPullRequestAssignedPullRequestBuilder statusesUrl(final String statusesUrl) {
        this.statusesUrl = statusesUrl;
        return this;
    }

    public GitHubWebhookPullRequestAssignedPullRequestBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubWebhookPullRequestAssignedPullRequestBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookPullRequestAssignedPullRequestBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookPullRequestAssignedPullRequestBuilder user(final GitHubWebhookIssueAssignee user) {
        this.user = user;
        return this;
    }

    public GitHubWebhookPullRequestAssignedPullRequest build() {
        return new GitHubWebhookPullRequestAssignedPullRequest(links, activeLockReason, additions, assignee, assignees, authorAssociation, autoMerge, base, body, changedFiles, closedAt, comments, commentsUrl, commits, commitsUrl, createdAt, deletions, diffUrl, draft, head, htmlUrl, id, issueUrl, labels, locked, maintainerCanModify, mergeable, mergeableState, merged, mergedAt, mergedBy, milestone, nodeId, number, patchUrl, rebaseable, requestedReviewers, requestedTeams, reviewCommentUrl, reviewComments, reviewCommentsUrl, stack, state, statusesUrl, title, updatedAt, url, user);
    }
}
