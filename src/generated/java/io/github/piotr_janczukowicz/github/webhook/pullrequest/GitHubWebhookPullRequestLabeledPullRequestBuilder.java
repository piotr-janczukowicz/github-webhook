package io.github.piotr_janczukowicz.github.webhook.pullrequest;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueActiveLockReason;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueAssignee;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueAuthorAssociation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssuesEditedIssueAssignee;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookMilestone;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookMilestoneState;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestAutoMerge;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestLabeledLabel;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestLinks;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestLockedPullRequestRequestedReviewer;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestStack;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookTeam;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Generated
public final class GitHubWebhookPullRequestLabeledPullRequestBuilder {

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
    private List<GitHubWebhookPullRequestLabeledLabel> labels;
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

    private GitHubWebhookPullRequestLabeledPullRequestBuilder() {}

    public static GitHubWebhookPullRequestLabeledPullRequestBuilder builder() {
        return new GitHubWebhookPullRequestLabeledPullRequestBuilder();
    }

    public static GitHubWebhookPullRequestLabeledPullRequestBuilder builder(final GitHubWebhookPullRequestLabeledPullRequest from) {
        return new GitHubWebhookPullRequestLabeledPullRequestBuilder()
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

    public GitHubWebhookPullRequestLabeledPullRequestBuilder links(final GitHubWebhookPullRequestLinks links) {
        this.links = links;
        return this;
    }

    public GitHubWebhookPullRequestLabeledPullRequestBuilder activeLockReason(final GitHubWebhookIssueActiveLockReason activeLockReason) {
        this.activeLockReason = activeLockReason;
        return this;
    }

    public GitHubWebhookPullRequestLabeledPullRequestBuilder additions(final Integer additions) {
        this.additions = additions;
        return this;
    }

    public GitHubWebhookPullRequestLabeledPullRequestBuilder assignee(final GitHubWebhookIssueAssignee assignee) {
        this.assignee = assignee;
        return this;
    }

    public GitHubWebhookPullRequestLabeledPullRequestBuilder assignees(final List<@Nullable GitHubWebhookIssuesEditedIssueAssignee> assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitHubWebhookPullRequestLabeledPullRequestBuilder authorAssociation(final GitHubWebhookIssueAuthorAssociation authorAssociation) {
        this.authorAssociation = authorAssociation;
        return this;
    }

    public GitHubWebhookPullRequestLabeledPullRequestBuilder autoMerge(final GitHubWebhookPullRequestAutoMerge autoMerge) {
        this.autoMerge = autoMerge;
        return this;
    }

    public GitHubWebhookPullRequestLabeledPullRequestBuilder base(final GitHubWebhookPullRequestLockedPullRequestBase base) {
        this.base = base;
        return this;
    }

    public GitHubWebhookPullRequestLabeledPullRequestBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubWebhookPullRequestLabeledPullRequestBuilder changedFiles(final Integer changedFiles) {
        this.changedFiles = changedFiles;
        return this;
    }

    public GitHubWebhookPullRequestLabeledPullRequestBuilder closedAt(final Instant closedAt) {
        this.closedAt = closedAt;
        return this;
    }

    public GitHubWebhookPullRequestLabeledPullRequestBuilder comments(final Integer comments) {
        this.comments = comments;
        return this;
    }

    public GitHubWebhookPullRequestLabeledPullRequestBuilder commentsUrl(final String commentsUrl) {
        this.commentsUrl = commentsUrl;
        return this;
    }

    public GitHubWebhookPullRequestLabeledPullRequestBuilder commits(final Integer commits) {
        this.commits = commits;
        return this;
    }

    public GitHubWebhookPullRequestLabeledPullRequestBuilder commitsUrl(final String commitsUrl) {
        this.commitsUrl = commitsUrl;
        return this;
    }

    public GitHubWebhookPullRequestLabeledPullRequestBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookPullRequestLabeledPullRequestBuilder deletions(final Integer deletions) {
        this.deletions = deletions;
        return this;
    }

    public GitHubWebhookPullRequestLabeledPullRequestBuilder diffUrl(final String diffUrl) {
        this.diffUrl = diffUrl;
        return this;
    }

    public GitHubWebhookPullRequestLabeledPullRequestBuilder draft(final boolean draft) {
        this.draft = draft;
        return this;
    }

    public GitHubWebhookPullRequestLabeledPullRequestBuilder head(final GitHubWebhookPullRequestLockedPullRequestHead head) {
        this.head = head;
        return this;
    }

    public GitHubWebhookPullRequestLabeledPullRequestBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookPullRequestLabeledPullRequestBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookPullRequestLabeledPullRequestBuilder issueUrl(final String issueUrl) {
        this.issueUrl = issueUrl;
        return this;
    }

    public GitHubWebhookPullRequestLabeledPullRequestBuilder labels(final List<GitHubWebhookPullRequestLabeledLabel> labels) {
        this.labels = labels;
        return this;
    }

    public GitHubWebhookPullRequestLabeledPullRequestBuilder locked(final boolean locked) {
        this.locked = locked;
        return this;
    }

    public GitHubWebhookPullRequestLabeledPullRequestBuilder maintainerCanModify(final Boolean maintainerCanModify) {
        this.maintainerCanModify = maintainerCanModify;
        return this;
    }

    public GitHubWebhookPullRequestLabeledPullRequestBuilder mergeable(final Boolean mergeable) {
        this.mergeable = mergeable;
        return this;
    }

    public GitHubWebhookPullRequestLabeledPullRequestBuilder mergeableState(final String mergeableState) {
        this.mergeableState = mergeableState;
        return this;
    }

    public GitHubWebhookPullRequestLabeledPullRequestBuilder merged(final Boolean merged) {
        this.merged = merged;
        return this;
    }

    public GitHubWebhookPullRequestLabeledPullRequestBuilder mergedAt(final Instant mergedAt) {
        this.mergedAt = mergedAt;
        return this;
    }

    public GitHubWebhookPullRequestLabeledPullRequestBuilder mergedBy(final GitHubWebhookIssueAssignee mergedBy) {
        this.mergedBy = mergedBy;
        return this;
    }

    public GitHubWebhookPullRequestLabeledPullRequestBuilder milestone(final GitHubWebhookMilestone milestone) {
        this.milestone = milestone;
        return this;
    }

    public GitHubWebhookPullRequestLabeledPullRequestBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookPullRequestLabeledPullRequestBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubWebhookPullRequestLabeledPullRequestBuilder patchUrl(final String patchUrl) {
        this.patchUrl = patchUrl;
        return this;
    }

    public GitHubWebhookPullRequestLabeledPullRequestBuilder rebaseable(final Boolean rebaseable) {
        this.rebaseable = rebaseable;
        return this;
    }

    public GitHubWebhookPullRequestLabeledPullRequestBuilder requestedReviewers(final List<GitHubWebhookPullRequestLockedPullRequestRequestedReviewer> requestedReviewers) {
        this.requestedReviewers = requestedReviewers;
        return this;
    }

    public GitHubWebhookPullRequestLabeledPullRequestBuilder requestedTeams(final List<GitHubWebhookTeam> requestedTeams) {
        this.requestedTeams = requestedTeams;
        return this;
    }

    public GitHubWebhookPullRequestLabeledPullRequestBuilder reviewCommentUrl(final String reviewCommentUrl) {
        this.reviewCommentUrl = reviewCommentUrl;
        return this;
    }

    public GitHubWebhookPullRequestLabeledPullRequestBuilder reviewComments(final Integer reviewComments) {
        this.reviewComments = reviewComments;
        return this;
    }

    public GitHubWebhookPullRequestLabeledPullRequestBuilder reviewCommentsUrl(final String reviewCommentsUrl) {
        this.reviewCommentsUrl = reviewCommentsUrl;
        return this;
    }

    public GitHubWebhookPullRequestLabeledPullRequestBuilder stack(final GitHubWebhookPullRequestStack stack) {
        this.stack = stack;
        return this;
    }

    public GitHubWebhookPullRequestLabeledPullRequestBuilder state(final GitHubWebhookMilestoneState state) {
        this.state = state;
        return this;
    }

    public GitHubWebhookPullRequestLabeledPullRequestBuilder statusesUrl(final String statusesUrl) {
        this.statusesUrl = statusesUrl;
        return this;
    }

    public GitHubWebhookPullRequestLabeledPullRequestBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubWebhookPullRequestLabeledPullRequestBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookPullRequestLabeledPullRequestBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookPullRequestLabeledPullRequestBuilder user(final GitHubWebhookIssueAssignee user) {
        this.user = user;
        return this;
    }

    public GitHubWebhookPullRequestLabeledPullRequest build() {
        return new GitHubWebhookPullRequestLabeledPullRequest(links, activeLockReason, additions, assignee, assignees, authorAssociation, autoMerge, base, body, changedFiles, closedAt, comments, commentsUrl, commits, commitsUrl, createdAt, deletions, diffUrl, draft, head, htmlUrl, id, issueUrl, labels, locked, maintainerCanModify, mergeable, mergeableState, merged, mergedAt, mergedBy, milestone, nodeId, number, patchUrl, rebaseable, requestedReviewers, requestedTeams, reviewCommentUrl, reviewComments, reviewCommentsUrl, stack, state, statusesUrl, title, updatedAt, url, user);
    }
}
