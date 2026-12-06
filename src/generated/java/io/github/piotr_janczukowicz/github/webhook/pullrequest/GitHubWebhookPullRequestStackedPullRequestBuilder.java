package io.github.piotr_janczukowicz.github.webhook.pullrequest;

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
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestLockedPullRequestRequestedReviewer;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestStack;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookTeam;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Generated
public final class GitHubWebhookPullRequestStackedPullRequestBuilder {

    private GitHubWebhookPullRequestLinks links;
    private GitHubWebhookIssueActiveLockReason activeLockReason;
    private Integer additions;
    private GitHubWebhookIssueAssignee assignee;
    private List<@Nullable GitHubWebhookIssuesEditedIssueAssignee> assignees;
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
    private GitHubWebhookIssueAssignee mergedBy;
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

    private GitHubWebhookPullRequestStackedPullRequestBuilder() {}

    public static GitHubWebhookPullRequestStackedPullRequestBuilder builder() {
        return new GitHubWebhookPullRequestStackedPullRequestBuilder();
    }

    public static GitHubWebhookPullRequestStackedPullRequestBuilder builder(final GitHubWebhookPullRequestStackedPullRequest from) {
        return new GitHubWebhookPullRequestStackedPullRequestBuilder()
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

    public GitHubWebhookPullRequestStackedPullRequestBuilder links(final GitHubWebhookPullRequestLinks links) {
        this.links = links;
        return this;
    }

    public GitHubWebhookPullRequestStackedPullRequestBuilder activeLockReason(final GitHubWebhookIssueActiveLockReason activeLockReason) {
        this.activeLockReason = activeLockReason;
        return this;
    }

    public GitHubWebhookPullRequestStackedPullRequestBuilder additions(final Integer additions) {
        this.additions = additions;
        return this;
    }

    public GitHubWebhookPullRequestStackedPullRequestBuilder assignee(final GitHubWebhookIssueAssignee assignee) {
        this.assignee = assignee;
        return this;
    }

    public GitHubWebhookPullRequestStackedPullRequestBuilder assignees(final List<@Nullable GitHubWebhookIssuesEditedIssueAssignee> assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitHubWebhookPullRequestStackedPullRequestBuilder authorAssociation(final GitHubWebhookIssueAuthorAssociation authorAssociation) {
        this.authorAssociation = authorAssociation;
        return this;
    }

    public GitHubWebhookPullRequestStackedPullRequestBuilder autoMerge(final GitHubWebhookPullRequestAutoMerge autoMerge) {
        this.autoMerge = autoMerge;
        return this;
    }

    public GitHubWebhookPullRequestStackedPullRequestBuilder base(final GitHubWebhookPullRequestLockedPullRequestBase base) {
        this.base = base;
        return this;
    }

    public GitHubWebhookPullRequestStackedPullRequestBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubWebhookPullRequestStackedPullRequestBuilder changedFiles(final Integer changedFiles) {
        this.changedFiles = changedFiles;
        return this;
    }

    public GitHubWebhookPullRequestStackedPullRequestBuilder closedAt(final Instant closedAt) {
        this.closedAt = closedAt;
        return this;
    }

    public GitHubWebhookPullRequestStackedPullRequestBuilder comments(final Integer comments) {
        this.comments = comments;
        return this;
    }

    public GitHubWebhookPullRequestStackedPullRequestBuilder commentsUrl(final String commentsUrl) {
        this.commentsUrl = commentsUrl;
        return this;
    }

    public GitHubWebhookPullRequestStackedPullRequestBuilder commits(final Integer commits) {
        this.commits = commits;
        return this;
    }

    public GitHubWebhookPullRequestStackedPullRequestBuilder commitsUrl(final String commitsUrl) {
        this.commitsUrl = commitsUrl;
        return this;
    }

    public GitHubWebhookPullRequestStackedPullRequestBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookPullRequestStackedPullRequestBuilder deletions(final Integer deletions) {
        this.deletions = deletions;
        return this;
    }

    public GitHubWebhookPullRequestStackedPullRequestBuilder diffUrl(final String diffUrl) {
        this.diffUrl = diffUrl;
        return this;
    }

    public GitHubWebhookPullRequestStackedPullRequestBuilder draft(final boolean draft) {
        this.draft = draft;
        return this;
    }

    public GitHubWebhookPullRequestStackedPullRequestBuilder head(final GitHubWebhookPullRequestLockedPullRequestHead head) {
        this.head = head;
        return this;
    }

    public GitHubWebhookPullRequestStackedPullRequestBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookPullRequestStackedPullRequestBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookPullRequestStackedPullRequestBuilder issueUrl(final String issueUrl) {
        this.issueUrl = issueUrl;
        return this;
    }

    public GitHubWebhookPullRequestStackedPullRequestBuilder labels(final List<GitHubWebhookLabel> labels) {
        this.labels = labels;
        return this;
    }

    public GitHubWebhookPullRequestStackedPullRequestBuilder locked(final boolean locked) {
        this.locked = locked;
        return this;
    }

    public GitHubWebhookPullRequestStackedPullRequestBuilder maintainerCanModify(final Boolean maintainerCanModify) {
        this.maintainerCanModify = maintainerCanModify;
        return this;
    }

    public GitHubWebhookPullRequestStackedPullRequestBuilder mergeable(final Boolean mergeable) {
        this.mergeable = mergeable;
        return this;
    }

    public GitHubWebhookPullRequestStackedPullRequestBuilder mergeableState(final String mergeableState) {
        this.mergeableState = mergeableState;
        return this;
    }

    public GitHubWebhookPullRequestStackedPullRequestBuilder merged(final Boolean merged) {
        this.merged = merged;
        return this;
    }

    public GitHubWebhookPullRequestStackedPullRequestBuilder mergedAt(final Instant mergedAt) {
        this.mergedAt = mergedAt;
        return this;
    }

    public GitHubWebhookPullRequestStackedPullRequestBuilder mergedBy(final GitHubWebhookIssueAssignee mergedBy) {
        this.mergedBy = mergedBy;
        return this;
    }

    public GitHubWebhookPullRequestStackedPullRequestBuilder milestone(final GitHubWebhookMilestone milestone) {
        this.milestone = milestone;
        return this;
    }

    public GitHubWebhookPullRequestStackedPullRequestBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookPullRequestStackedPullRequestBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubWebhookPullRequestStackedPullRequestBuilder patchUrl(final String patchUrl) {
        this.patchUrl = patchUrl;
        return this;
    }

    public GitHubWebhookPullRequestStackedPullRequestBuilder rebaseable(final Boolean rebaseable) {
        this.rebaseable = rebaseable;
        return this;
    }

    public GitHubWebhookPullRequestStackedPullRequestBuilder requestedReviewers(final List<GitHubWebhookPullRequestLockedPullRequestRequestedReviewer> requestedReviewers) {
        this.requestedReviewers = requestedReviewers;
        return this;
    }

    public GitHubWebhookPullRequestStackedPullRequestBuilder requestedTeams(final List<GitHubWebhookTeam> requestedTeams) {
        this.requestedTeams = requestedTeams;
        return this;
    }

    public GitHubWebhookPullRequestStackedPullRequestBuilder reviewCommentUrl(final String reviewCommentUrl) {
        this.reviewCommentUrl = reviewCommentUrl;
        return this;
    }

    public GitHubWebhookPullRequestStackedPullRequestBuilder reviewComments(final Integer reviewComments) {
        this.reviewComments = reviewComments;
        return this;
    }

    public GitHubWebhookPullRequestStackedPullRequestBuilder reviewCommentsUrl(final String reviewCommentsUrl) {
        this.reviewCommentsUrl = reviewCommentsUrl;
        return this;
    }

    public GitHubWebhookPullRequestStackedPullRequestBuilder stack(final GitHubWebhookPullRequestStack stack) {
        this.stack = stack;
        return this;
    }

    public GitHubWebhookPullRequestStackedPullRequestBuilder state(final GitHubWebhookMilestoneState state) {
        this.state = state;
        return this;
    }

    public GitHubWebhookPullRequestStackedPullRequestBuilder statusesUrl(final String statusesUrl) {
        this.statusesUrl = statusesUrl;
        return this;
    }

    public GitHubWebhookPullRequestStackedPullRequestBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubWebhookPullRequestStackedPullRequestBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookPullRequestStackedPullRequestBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookPullRequestStackedPullRequestBuilder user(final GitHubWebhookIssueAssignee user) {
        this.user = user;
        return this;
    }

    public GitHubWebhookPullRequestStackedPullRequest build() {
        return new GitHubWebhookPullRequestStackedPullRequest(links, activeLockReason, additions, assignee, assignees, authorAssociation, autoMerge, base, body, changedFiles, closedAt, comments, commentsUrl, commits, commitsUrl, createdAt, deletions, diffUrl, draft, head, htmlUrl, id, issueUrl, labels, locked, maintainerCanModify, mergeable, mergeableState, merged, mergedAt, mergedBy, milestone, nodeId, number, patchUrl, rebaseable, requestedReviewers, requestedTeams, reviewCommentUrl, reviewComments, reviewCommentsUrl, stack, state, statusesUrl, title, updatedAt, url, user);
    }
}
