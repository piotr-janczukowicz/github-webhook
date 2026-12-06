package io.github.piotr_janczukowicz.github.webhook.issues;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueActiveLockReason;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueAuthorAssociation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueComment;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueDependenciesSummary;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueFieldValue;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssuePerformedViaGithubApp;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssuePullRequest;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueStatus;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueType;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookLabel;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookMilestoneState;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookReactions;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSubIssuesSummary;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Generated
public final class GitHubWebhookIssuesTransferredChangesNewIssueBuilder {

    private GitHubWebhookIssueActiveLockReason activeLockReason;
    private GitHubWebhookUser assignee;
    private List<@Nullable GitHubWebhookUser> assignees;
    private GitHubWebhookIssueAuthorAssociation authorAssociation;
    private String body;
    private Instant closedAt;
    private int comments;
    private String commentsUrl;
    private Instant createdAt;
    private Boolean draft;
    private String eventsUrl;
    private String htmlUrl;
    private long id;
    private List<GitHubWebhookLabel> labels;
    private String labelsUrl;
    private Boolean locked;
    private GitHubWebhookIssuesLockedIssueMilestone milestone;
    private String nodeId;
    private int number;
    private GitHubWebhookIssuePerformedViaGithubApp performedViaGithubApp;
    private GitHubWebhookIssuePullRequest pullRequest;
    private GitHubWebhookReactions reactions;
    private String repositoryUrl;
    private GitHubWebhookIssueComment pinnedComment;
    private GitHubWebhookSubIssuesSummary subIssuesSummary;
    private GitHubWebhookIssueDependenciesSummary issueDependenciesSummary;
    private List<GitHubWebhookIssueFieldValue> issueFieldValues;
    private GitHubWebhookIssueStatus status;
    private GitHubWebhookMilestoneState state;
    private String stateReason;
    private String timelineUrl;
    private String title;
    private GitHubWebhookIssueType type;
    private Instant updatedAt;
    private String url;
    private GitHubWebhookUser user;

    private GitHubWebhookIssuesTransferredChangesNewIssueBuilder() {}

    public static GitHubWebhookIssuesTransferredChangesNewIssueBuilder builder() {
        return new GitHubWebhookIssuesTransferredChangesNewIssueBuilder();
    }

    public static GitHubWebhookIssuesTransferredChangesNewIssueBuilder builder(final GitHubWebhookIssuesTransferredChangesNewIssue from) {
        return new GitHubWebhookIssuesTransferredChangesNewIssueBuilder()
                .activeLockReason(from.activeLockReason())
                .assignee(from.assignee())
                .assignees(from.assignees())
                .authorAssociation(from.authorAssociation())
                .body(from.body())
                .closedAt(from.closedAt())
                .comments(from.comments())
                .commentsUrl(from.commentsUrl())
                .createdAt(from.createdAt())
                .draft(from.draft())
                .eventsUrl(from.eventsUrl())
                .htmlUrl(from.htmlUrl())
                .id(from.id())
                .labels(from.labels())
                .labelsUrl(from.labelsUrl())
                .locked(from.locked())
                .milestone(from.milestone())
                .nodeId(from.nodeId())
                .number(from.number())
                .performedViaGithubApp(from.performedViaGithubApp())
                .pullRequest(from.pullRequest())
                .reactions(from.reactions())
                .repositoryUrl(from.repositoryUrl())
                .pinnedComment(from.pinnedComment())
                .subIssuesSummary(from.subIssuesSummary())
                .issueDependenciesSummary(from.issueDependenciesSummary())
                .issueFieldValues(from.issueFieldValues())
                .status(from.status())
                .state(from.state())
                .stateReason(from.stateReason())
                .timelineUrl(from.timelineUrl())
                .title(from.title())
                .type(from.type())
                .updatedAt(from.updatedAt())
                .url(from.url())
                .user(from.user());
    }

    public GitHubWebhookIssuesTransferredChangesNewIssueBuilder activeLockReason(final GitHubWebhookIssueActiveLockReason activeLockReason) {
        this.activeLockReason = activeLockReason;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewIssueBuilder assignee(final GitHubWebhookUser assignee) {
        this.assignee = assignee;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewIssueBuilder assignees(final List<@Nullable GitHubWebhookUser> assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewIssueBuilder authorAssociation(final GitHubWebhookIssueAuthorAssociation authorAssociation) {
        this.authorAssociation = authorAssociation;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewIssueBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewIssueBuilder closedAt(final Instant closedAt) {
        this.closedAt = closedAt;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewIssueBuilder comments(final int comments) {
        this.comments = comments;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewIssueBuilder commentsUrl(final String commentsUrl) {
        this.commentsUrl = commentsUrl;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewIssueBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewIssueBuilder draft(final Boolean draft) {
        this.draft = draft;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewIssueBuilder eventsUrl(final String eventsUrl) {
        this.eventsUrl = eventsUrl;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewIssueBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewIssueBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewIssueBuilder labels(final List<GitHubWebhookLabel> labels) {
        this.labels = labels;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewIssueBuilder labelsUrl(final String labelsUrl) {
        this.labelsUrl = labelsUrl;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewIssueBuilder locked(final Boolean locked) {
        this.locked = locked;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewIssueBuilder milestone(final GitHubWebhookIssuesLockedIssueMilestone milestone) {
        this.milestone = milestone;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewIssueBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewIssueBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewIssueBuilder performedViaGithubApp(final GitHubWebhookIssuePerformedViaGithubApp performedViaGithubApp) {
        this.performedViaGithubApp = performedViaGithubApp;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewIssueBuilder pullRequest(final GitHubWebhookIssuePullRequest pullRequest) {
        this.pullRequest = pullRequest;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewIssueBuilder reactions(final GitHubWebhookReactions reactions) {
        this.reactions = reactions;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewIssueBuilder repositoryUrl(final String repositoryUrl) {
        this.repositoryUrl = repositoryUrl;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewIssueBuilder pinnedComment(final GitHubWebhookIssueComment pinnedComment) {
        this.pinnedComment = pinnedComment;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewIssueBuilder subIssuesSummary(final GitHubWebhookSubIssuesSummary subIssuesSummary) {
        this.subIssuesSummary = subIssuesSummary;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewIssueBuilder issueDependenciesSummary(final GitHubWebhookIssueDependenciesSummary issueDependenciesSummary) {
        this.issueDependenciesSummary = issueDependenciesSummary;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewIssueBuilder issueFieldValues(final List<GitHubWebhookIssueFieldValue> issueFieldValues) {
        this.issueFieldValues = issueFieldValues;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewIssueBuilder status(final GitHubWebhookIssueStatus status) {
        this.status = status;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewIssueBuilder state(final GitHubWebhookMilestoneState state) {
        this.state = state;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewIssueBuilder stateReason(final String stateReason) {
        this.stateReason = stateReason;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewIssueBuilder timelineUrl(final String timelineUrl) {
        this.timelineUrl = timelineUrl;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewIssueBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewIssueBuilder type(final GitHubWebhookIssueType type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewIssueBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewIssueBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewIssueBuilder user(final GitHubWebhookUser user) {
        this.user = user;
        return this;
    }

    public GitHubWebhookIssuesTransferredChangesNewIssue build() {
        return new GitHubWebhookIssuesTransferredChangesNewIssue(activeLockReason, assignee, assignees, authorAssociation, body, closedAt, comments, commentsUrl, createdAt, draft, eventsUrl, htmlUrl, id, labels, labelsUrl, locked, milestone, nodeId, number, performedViaGithubApp, pullRequest, reactions, repositoryUrl, pinnedComment, subIssuesSummary, issueDependenciesSummary, issueFieldValues, status, state, stateReason, timelineUrl, title, type, updatedAt, url, user);
    }
}
