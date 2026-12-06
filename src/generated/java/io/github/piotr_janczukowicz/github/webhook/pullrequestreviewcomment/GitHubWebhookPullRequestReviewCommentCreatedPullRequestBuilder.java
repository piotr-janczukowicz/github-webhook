package io.github.piotr_janczukowicz.github.webhook.pullrequestreviewcomment;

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
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestReviewCommentCreatedPullRequestRequestedReviewer;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestStack;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookTeam;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Generated
public final class GitHubWebhookPullRequestReviewCommentCreatedPullRequestBuilder {

    private GitHubWebhookPullRequestLinks links;
    private GitHubWebhookIssueActiveLockReason activeLockReason;
    private GitHubWebhookIssueAssignee assignee;
    private List<@Nullable GitHubWebhookIssuesEditedIssueAssignee> assignees;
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
    private GitHubWebhookPullRequestReviewCommentCreatedPullRequestHead head;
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
    private List<GitHubWebhookPullRequestReviewCommentCreatedPullRequestRequestedReviewer> requestedReviewers;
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

    private GitHubWebhookPullRequestReviewCommentCreatedPullRequestBuilder() {}

    public static GitHubWebhookPullRequestReviewCommentCreatedPullRequestBuilder builder() {
        return new GitHubWebhookPullRequestReviewCommentCreatedPullRequestBuilder();
    }

    public static GitHubWebhookPullRequestReviewCommentCreatedPullRequestBuilder builder(final GitHubWebhookPullRequestReviewCommentCreatedPullRequest from) {
        return new GitHubWebhookPullRequestReviewCommentCreatedPullRequestBuilder()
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

    public GitHubWebhookPullRequestReviewCommentCreatedPullRequestBuilder links(final GitHubWebhookPullRequestLinks links) {
        this.links = links;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedPullRequestBuilder activeLockReason(final GitHubWebhookIssueActiveLockReason activeLockReason) {
        this.activeLockReason = activeLockReason;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedPullRequestBuilder assignee(final GitHubWebhookIssueAssignee assignee) {
        this.assignee = assignee;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedPullRequestBuilder assignees(final List<@Nullable GitHubWebhookIssuesEditedIssueAssignee> assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedPullRequestBuilder authorAssociation(final GitHubWebhookIssueAuthorAssociation authorAssociation) {
        this.authorAssociation = authorAssociation;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedPullRequestBuilder autoMerge(final GitHubWebhookPullRequestAutoMerge autoMerge) {
        this.autoMerge = autoMerge;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedPullRequestBuilder base(final GitHubWebhookPullRequestReviewCommentEditedPullRequestBase base) {
        this.base = base;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedPullRequestBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedPullRequestBuilder closedAt(final Instant closedAt) {
        this.closedAt = closedAt;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedPullRequestBuilder commentsUrl(final String commentsUrl) {
        this.commentsUrl = commentsUrl;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedPullRequestBuilder commitsUrl(final String commitsUrl) {
        this.commitsUrl = commitsUrl;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedPullRequestBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedPullRequestBuilder diffUrl(final String diffUrl) {
        this.diffUrl = diffUrl;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedPullRequestBuilder draft(final Boolean draft) {
        this.draft = draft;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedPullRequestBuilder head(final GitHubWebhookPullRequestReviewCommentCreatedPullRequestHead head) {
        this.head = head;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedPullRequestBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedPullRequestBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedPullRequestBuilder issueUrl(final String issueUrl) {
        this.issueUrl = issueUrl;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedPullRequestBuilder labels(final List<GitHubWebhookLabel> labels) {
        this.labels = labels;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedPullRequestBuilder locked(final boolean locked) {
        this.locked = locked;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedPullRequestBuilder mergedAt(final Instant mergedAt) {
        this.mergedAt = mergedAt;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedPullRequestBuilder milestone(final GitHubWebhookMilestone milestone) {
        this.milestone = milestone;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedPullRequestBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedPullRequestBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedPullRequestBuilder patchUrl(final String patchUrl) {
        this.patchUrl = patchUrl;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedPullRequestBuilder requestedReviewers(final List<GitHubWebhookPullRequestReviewCommentCreatedPullRequestRequestedReviewer> requestedReviewers) {
        this.requestedReviewers = requestedReviewers;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedPullRequestBuilder requestedTeams(final List<GitHubWebhookTeam> requestedTeams) {
        this.requestedTeams = requestedTeams;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedPullRequestBuilder reviewCommentUrl(final String reviewCommentUrl) {
        this.reviewCommentUrl = reviewCommentUrl;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedPullRequestBuilder reviewCommentsUrl(final String reviewCommentsUrl) {
        this.reviewCommentsUrl = reviewCommentsUrl;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedPullRequestBuilder stack(final GitHubWebhookPullRequestStack stack) {
        this.stack = stack;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedPullRequestBuilder state(final GitHubWebhookMilestoneState state) {
        this.state = state;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedPullRequestBuilder statusesUrl(final String statusesUrl) {
        this.statusesUrl = statusesUrl;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedPullRequestBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedPullRequestBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedPullRequestBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedPullRequestBuilder user(final GitHubWebhookIssueAssignee user) {
        this.user = user;
        return this;
    }

    public GitHubWebhookPullRequestReviewCommentCreatedPullRequest build() {
        return new GitHubWebhookPullRequestReviewCommentCreatedPullRequest(links, activeLockReason, assignee, assignees, authorAssociation, autoMerge, base, body, closedAt, commentsUrl, commitsUrl, createdAt, diffUrl, draft, head, htmlUrl, id, issueUrl, labels, locked, mergedAt, milestone, nodeId, number, patchUrl, requestedReviewers, requestedTeams, reviewCommentUrl, reviewCommentsUrl, stack, state, statusesUrl, title, updatedAt, url, user);
    }
}
