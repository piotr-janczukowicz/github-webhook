package io.github.piotr_janczukowicz.github.webhook.pullrequest;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookAutoMerge;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueAuthorAssociation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookMilestoneState;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestBase;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestLabel;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestLinks;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestMilestone;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestStack;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRepositoryMergeCommitMessage;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRepositoryMergeCommitTitle;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRepositorySquashMergeCommitMessage;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookRepositorySquashMergeCommitTitle;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookTeamSimple;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubWebhookPullRequestBuilder {

    private String url;
    private long id;
    private String nodeId;
    private String htmlUrl;
    private String diffUrl;
    private String patchUrl;
    private String issueUrl;
    private String commitsUrl;
    private String reviewCommentsUrl;
    private String reviewCommentUrl;
    private String commentsUrl;
    private String statusesUrl;
    private int number;
    private GitHubWebhookMilestoneState state;
    private boolean locked;
    private String title;
    private GitHubWebhookSimpleUser user;
    private String body;
    private List<GitHubWebhookPullRequestLabel> labels;
    private GitHubWebhookPullRequestMilestone milestone;
    private String activeLockReason;
    private Instant createdAt;
    private Instant updatedAt;
    private Instant closedAt;
    private Instant mergedAt;
    private List<GitHubWebhookSimpleUser> assignees;
    private List<GitHubWebhookSimpleUser> requestedReviewers;
    private List<GitHubWebhookTeamSimple> requestedTeams;
    private GitHubWebhookPullRequestBase head;
    private GitHubWebhookPullRequestBase base;
    private GitHubWebhookPullRequestLinks links;
    private GitHubWebhookIssueAuthorAssociation authorAssociation;
    private GitHubWebhookAutoMerge autoMerge;
    private GitHubWebhookPullRequestStack stack;
    private Boolean draft;
    private boolean merged;
    private Boolean mergeable;
    private Boolean rebaseable;
    private String mergeableState;
    private GitHubWebhookSimpleUser mergedBy;
    private int comments;
    private int reviewComments;
    private boolean maintainerCanModify;
    private int commits;
    private int additions;
    private int deletions;
    private int changedFiles;
    private Boolean allowAutoMerge;
    private Boolean allowUpdateBranch;
    private Boolean deleteBranchOnMerge;
    private GitHubWebhookRepositoryMergeCommitMessage mergeCommitMessage;
    private GitHubWebhookRepositoryMergeCommitTitle mergeCommitTitle;
    private GitHubWebhookRepositorySquashMergeCommitMessage squashMergeCommitMessage;
    private GitHubWebhookRepositorySquashMergeCommitTitle squashMergeCommitTitle;
    private Boolean useSquashPrTitleAsDefault;

    private GitHubWebhookPullRequestBuilder() {}

    public static GitHubWebhookPullRequestBuilder builder() {
        return new GitHubWebhookPullRequestBuilder();
    }

    public static GitHubWebhookPullRequestBuilder builder(final GitHubWebhookPullRequest from) {
        return new GitHubWebhookPullRequestBuilder()
                .url(from.url())
                .id(from.id())
                .nodeId(from.nodeId())
                .htmlUrl(from.htmlUrl())
                .diffUrl(from.diffUrl())
                .patchUrl(from.patchUrl())
                .issueUrl(from.issueUrl())
                .commitsUrl(from.commitsUrl())
                .reviewCommentsUrl(from.reviewCommentsUrl())
                .reviewCommentUrl(from.reviewCommentUrl())
                .commentsUrl(from.commentsUrl())
                .statusesUrl(from.statusesUrl())
                .number(from.number())
                .state(from.state())
                .locked(from.locked())
                .title(from.title())
                .user(from.user())
                .body(from.body())
                .labels(from.labels())
                .milestone(from.milestone())
                .activeLockReason(from.activeLockReason())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .closedAt(from.closedAt())
                .mergedAt(from.mergedAt())
                .assignees(from.assignees())
                .requestedReviewers(from.requestedReviewers())
                .requestedTeams(from.requestedTeams())
                .head(from.head())
                .base(from.base())
                .links(from.links())
                .authorAssociation(from.authorAssociation())
                .autoMerge(from.autoMerge())
                .stack(from.stack())
                .draft(from.draft())
                .merged(from.merged())
                .mergeable(from.mergeable())
                .rebaseable(from.rebaseable())
                .mergeableState(from.mergeableState())
                .mergedBy(from.mergedBy())
                .comments(from.comments())
                .reviewComments(from.reviewComments())
                .maintainerCanModify(from.maintainerCanModify())
                .commits(from.commits())
                .additions(from.additions())
                .deletions(from.deletions())
                .changedFiles(from.changedFiles())
                .allowAutoMerge(from.allowAutoMerge())
                .allowUpdateBranch(from.allowUpdateBranch())
                .deleteBranchOnMerge(from.deleteBranchOnMerge())
                .mergeCommitMessage(from.mergeCommitMessage())
                .mergeCommitTitle(from.mergeCommitTitle())
                .squashMergeCommitMessage(from.squashMergeCommitMessage())
                .squashMergeCommitTitle(from.squashMergeCommitTitle())
                .useSquashPrTitleAsDefault(from.useSquashPrTitleAsDefault());
    }

    public GitHubWebhookPullRequestBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookPullRequestBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookPullRequestBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookPullRequestBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookPullRequestBuilder diffUrl(final String diffUrl) {
        this.diffUrl = diffUrl;
        return this;
    }

    public GitHubWebhookPullRequestBuilder patchUrl(final String patchUrl) {
        this.patchUrl = patchUrl;
        return this;
    }

    public GitHubWebhookPullRequestBuilder issueUrl(final String issueUrl) {
        this.issueUrl = issueUrl;
        return this;
    }

    public GitHubWebhookPullRequestBuilder commitsUrl(final String commitsUrl) {
        this.commitsUrl = commitsUrl;
        return this;
    }

    public GitHubWebhookPullRequestBuilder reviewCommentsUrl(final String reviewCommentsUrl) {
        this.reviewCommentsUrl = reviewCommentsUrl;
        return this;
    }

    public GitHubWebhookPullRequestBuilder reviewCommentUrl(final String reviewCommentUrl) {
        this.reviewCommentUrl = reviewCommentUrl;
        return this;
    }

    public GitHubWebhookPullRequestBuilder commentsUrl(final String commentsUrl) {
        this.commentsUrl = commentsUrl;
        return this;
    }

    public GitHubWebhookPullRequestBuilder statusesUrl(final String statusesUrl) {
        this.statusesUrl = statusesUrl;
        return this;
    }

    public GitHubWebhookPullRequestBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubWebhookPullRequestBuilder state(final GitHubWebhookMilestoneState state) {
        this.state = state;
        return this;
    }

    public GitHubWebhookPullRequestBuilder locked(final boolean locked) {
        this.locked = locked;
        return this;
    }

    public GitHubWebhookPullRequestBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubWebhookPullRequestBuilder user(final GitHubWebhookSimpleUser user) {
        this.user = user;
        return this;
    }

    public GitHubWebhookPullRequestBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubWebhookPullRequestBuilder labels(final List<GitHubWebhookPullRequestLabel> labels) {
        this.labels = labels;
        return this;
    }

    public GitHubWebhookPullRequestBuilder milestone(final GitHubWebhookPullRequestMilestone milestone) {
        this.milestone = milestone;
        return this;
    }

    public GitHubWebhookPullRequestBuilder activeLockReason(final String activeLockReason) {
        this.activeLockReason = activeLockReason;
        return this;
    }

    public GitHubWebhookPullRequestBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookPullRequestBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookPullRequestBuilder closedAt(final Instant closedAt) {
        this.closedAt = closedAt;
        return this;
    }

    public GitHubWebhookPullRequestBuilder mergedAt(final Instant mergedAt) {
        this.mergedAt = mergedAt;
        return this;
    }

    public GitHubWebhookPullRequestBuilder assignees(final List<GitHubWebhookSimpleUser> assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitHubWebhookPullRequestBuilder requestedReviewers(final List<GitHubWebhookSimpleUser> requestedReviewers) {
        this.requestedReviewers = requestedReviewers;
        return this;
    }

    public GitHubWebhookPullRequestBuilder requestedTeams(final List<GitHubWebhookTeamSimple> requestedTeams) {
        this.requestedTeams = requestedTeams;
        return this;
    }

    public GitHubWebhookPullRequestBuilder head(final GitHubWebhookPullRequestBase head) {
        this.head = head;
        return this;
    }

    public GitHubWebhookPullRequestBuilder base(final GitHubWebhookPullRequestBase base) {
        this.base = base;
        return this;
    }

    public GitHubWebhookPullRequestBuilder links(final GitHubWebhookPullRequestLinks links) {
        this.links = links;
        return this;
    }

    public GitHubWebhookPullRequestBuilder authorAssociation(final GitHubWebhookIssueAuthorAssociation authorAssociation) {
        this.authorAssociation = authorAssociation;
        return this;
    }

    public GitHubWebhookPullRequestBuilder autoMerge(final GitHubWebhookAutoMerge autoMerge) {
        this.autoMerge = autoMerge;
        return this;
    }

    public GitHubWebhookPullRequestBuilder stack(final GitHubWebhookPullRequestStack stack) {
        this.stack = stack;
        return this;
    }

    public GitHubWebhookPullRequestBuilder draft(final Boolean draft) {
        this.draft = draft;
        return this;
    }

    public GitHubWebhookPullRequestBuilder merged(final boolean merged) {
        this.merged = merged;
        return this;
    }

    public GitHubWebhookPullRequestBuilder mergeable(final Boolean mergeable) {
        this.mergeable = mergeable;
        return this;
    }

    public GitHubWebhookPullRequestBuilder rebaseable(final Boolean rebaseable) {
        this.rebaseable = rebaseable;
        return this;
    }

    public GitHubWebhookPullRequestBuilder mergeableState(final String mergeableState) {
        this.mergeableState = mergeableState;
        return this;
    }

    public GitHubWebhookPullRequestBuilder mergedBy(final GitHubWebhookSimpleUser mergedBy) {
        this.mergedBy = mergedBy;
        return this;
    }

    public GitHubWebhookPullRequestBuilder comments(final int comments) {
        this.comments = comments;
        return this;
    }

    public GitHubWebhookPullRequestBuilder reviewComments(final int reviewComments) {
        this.reviewComments = reviewComments;
        return this;
    }

    public GitHubWebhookPullRequestBuilder maintainerCanModify(final boolean maintainerCanModify) {
        this.maintainerCanModify = maintainerCanModify;
        return this;
    }

    public GitHubWebhookPullRequestBuilder commits(final int commits) {
        this.commits = commits;
        return this;
    }

    public GitHubWebhookPullRequestBuilder additions(final int additions) {
        this.additions = additions;
        return this;
    }

    public GitHubWebhookPullRequestBuilder deletions(final int deletions) {
        this.deletions = deletions;
        return this;
    }

    public GitHubWebhookPullRequestBuilder changedFiles(final int changedFiles) {
        this.changedFiles = changedFiles;
        return this;
    }

    public GitHubWebhookPullRequestBuilder allowAutoMerge(final Boolean allowAutoMerge) {
        this.allowAutoMerge = allowAutoMerge;
        return this;
    }

    public GitHubWebhookPullRequestBuilder allowUpdateBranch(final Boolean allowUpdateBranch) {
        this.allowUpdateBranch = allowUpdateBranch;
        return this;
    }

    public GitHubWebhookPullRequestBuilder deleteBranchOnMerge(final Boolean deleteBranchOnMerge) {
        this.deleteBranchOnMerge = deleteBranchOnMerge;
        return this;
    }

    public GitHubWebhookPullRequestBuilder mergeCommitMessage(final GitHubWebhookRepositoryMergeCommitMessage mergeCommitMessage) {
        this.mergeCommitMessage = mergeCommitMessage;
        return this;
    }

    public GitHubWebhookPullRequestBuilder mergeCommitTitle(final GitHubWebhookRepositoryMergeCommitTitle mergeCommitTitle) {
        this.mergeCommitTitle = mergeCommitTitle;
        return this;
    }

    public GitHubWebhookPullRequestBuilder squashMergeCommitMessage(final GitHubWebhookRepositorySquashMergeCommitMessage squashMergeCommitMessage) {
        this.squashMergeCommitMessage = squashMergeCommitMessage;
        return this;
    }

    public GitHubWebhookPullRequestBuilder squashMergeCommitTitle(final GitHubWebhookRepositorySquashMergeCommitTitle squashMergeCommitTitle) {
        this.squashMergeCommitTitle = squashMergeCommitTitle;
        return this;
    }

    public GitHubWebhookPullRequestBuilder useSquashPrTitleAsDefault(final Boolean useSquashPrTitleAsDefault) {
        this.useSquashPrTitleAsDefault = useSquashPrTitleAsDefault;
        return this;
    }

    public GitHubWebhookPullRequest build() {
        return new GitHubWebhookPullRequest(url, id, nodeId, htmlUrl, diffUrl, patchUrl, issueUrl, commitsUrl, reviewCommentsUrl, reviewCommentUrl, commentsUrl, statusesUrl, number, state, locked, title, user, body, labels, milestone, activeLockReason, createdAt, updatedAt, closedAt, mergedAt, assignees, requestedReviewers, requestedTeams, head, base, links, authorAssociation, autoMerge, stack, draft, merged, mergeable, rebaseable, mergeableState, mergedBy, comments, reviewComments, maintainerCanModify, commits, additions, deletions, changedFiles, allowAutoMerge, allowUpdateBranch, deleteBranchOnMerge, mergeCommitMessage, mergeCommitTitle, squashMergeCommitMessage, squashMergeCommitTitle, useSquashPrTitleAsDefault);
    }
}
