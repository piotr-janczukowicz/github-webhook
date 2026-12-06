package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubWebhookIssueBuilder {

    private long id;
    private String nodeId;
    private String url;
    private String repositoryUrl;
    private String labelsUrl;
    private String commentsUrl;
    private String eventsUrl;
    private String htmlUrl;
    private int number;
    private String state;
    private GitHubWebhookIssueStatus status;
    private GitHubWebhookIssueStateReason stateReason;
    private String title;
    private String body;
    private GitHubWebhookSimpleUser user;
    private List<GitHubWebhookIssueLabel> labels;
    private List<GitHubWebhookSimpleUser> assignees;
    private GitHubWebhookPullRequestMilestone milestone;
    private boolean locked;
    private String activeLockReason;
    private int comments;
    private GitHubWebhookIssuePullRequest pullRequest;
    private Instant closedAt;
    private Instant createdAt;
    private Instant updatedAt;
    private Boolean draft;
    private GitHubWebhookSimpleUser closedBy;
    private String bodyHtml;
    private String bodyText;
    private String timelineUrl;
    private GitHubWebhookIssueType type;
    private GitHubWebhookRepository repository;
    private GitHubWebhookIntegration performedViaGithubApp;
    private GitHubWebhookIssueAuthorAssociation authorAssociation;
    private GitHubWebhookReactions reactions;
    private GitHubWebhookSubIssuesSummary subIssuesSummary;
    private String parentIssueUrl;
    private GitHubWebhookIssueComment pinnedComment;
    private GitHubWebhookIssueDependenciesSummary issueDependenciesSummary;
    private List<GitHubWebhookIssueFieldValue> issueFieldValues;

    private GitHubWebhookIssueBuilder() {}

    public static GitHubWebhookIssueBuilder builder() {
        return new GitHubWebhookIssueBuilder();
    }

    public static GitHubWebhookIssueBuilder builder(final GitHubWebhookIssue from) {
        return new GitHubWebhookIssueBuilder()
                .id(from.id())
                .nodeId(from.nodeId())
                .url(from.url())
                .repositoryUrl(from.repositoryUrl())
                .labelsUrl(from.labelsUrl())
                .commentsUrl(from.commentsUrl())
                .eventsUrl(from.eventsUrl())
                .htmlUrl(from.htmlUrl())
                .number(from.number())
                .state(from.state())
                .status(from.status())
                .stateReason(from.stateReason())
                .title(from.title())
                .body(from.body())
                .user(from.user())
                .labels(from.labels())
                .assignees(from.assignees())
                .milestone(from.milestone())
                .locked(from.locked())
                .activeLockReason(from.activeLockReason())
                .comments(from.comments())
                .pullRequest(from.pullRequest())
                .closedAt(from.closedAt())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .draft(from.draft())
                .closedBy(from.closedBy())
                .bodyHtml(from.bodyHtml())
                .bodyText(from.bodyText())
                .timelineUrl(from.timelineUrl())
                .type(from.type())
                .repository(from.repository())
                .performedViaGithubApp(from.performedViaGithubApp())
                .authorAssociation(from.authorAssociation())
                .reactions(from.reactions())
                .subIssuesSummary(from.subIssuesSummary())
                .parentIssueUrl(from.parentIssueUrl())
                .pinnedComment(from.pinnedComment())
                .issueDependenciesSummary(from.issueDependenciesSummary())
                .issueFieldValues(from.issueFieldValues());
    }

    public GitHubWebhookIssueBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookIssueBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookIssueBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookIssueBuilder repositoryUrl(final String repositoryUrl) {
        this.repositoryUrl = repositoryUrl;
        return this;
    }

    public GitHubWebhookIssueBuilder labelsUrl(final String labelsUrl) {
        this.labelsUrl = labelsUrl;
        return this;
    }

    public GitHubWebhookIssueBuilder commentsUrl(final String commentsUrl) {
        this.commentsUrl = commentsUrl;
        return this;
    }

    public GitHubWebhookIssueBuilder eventsUrl(final String eventsUrl) {
        this.eventsUrl = eventsUrl;
        return this;
    }

    public GitHubWebhookIssueBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookIssueBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubWebhookIssueBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitHubWebhookIssueBuilder status(final GitHubWebhookIssueStatus status) {
        this.status = status;
        return this;
    }

    public GitHubWebhookIssueBuilder stateReason(final GitHubWebhookIssueStateReason stateReason) {
        this.stateReason = stateReason;
        return this;
    }

    public GitHubWebhookIssueBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubWebhookIssueBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubWebhookIssueBuilder user(final GitHubWebhookSimpleUser user) {
        this.user = user;
        return this;
    }

    public GitHubWebhookIssueBuilder labels(final List<GitHubWebhookIssueLabel> labels) {
        this.labels = labels;
        return this;
    }

    public GitHubWebhookIssueBuilder assignees(final List<GitHubWebhookSimpleUser> assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitHubWebhookIssueBuilder milestone(final GitHubWebhookPullRequestMilestone milestone) {
        this.milestone = milestone;
        return this;
    }

    public GitHubWebhookIssueBuilder locked(final boolean locked) {
        this.locked = locked;
        return this;
    }

    public GitHubWebhookIssueBuilder activeLockReason(final String activeLockReason) {
        this.activeLockReason = activeLockReason;
        return this;
    }

    public GitHubWebhookIssueBuilder comments(final int comments) {
        this.comments = comments;
        return this;
    }

    public GitHubWebhookIssueBuilder pullRequest(final GitHubWebhookIssuePullRequest pullRequest) {
        this.pullRequest = pullRequest;
        return this;
    }

    public GitHubWebhookIssueBuilder closedAt(final Instant closedAt) {
        this.closedAt = closedAt;
        return this;
    }

    public GitHubWebhookIssueBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookIssueBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookIssueBuilder draft(final Boolean draft) {
        this.draft = draft;
        return this;
    }

    public GitHubWebhookIssueBuilder closedBy(final GitHubWebhookSimpleUser closedBy) {
        this.closedBy = closedBy;
        return this;
    }

    public GitHubWebhookIssueBuilder bodyHtml(final String bodyHtml) {
        this.bodyHtml = bodyHtml;
        return this;
    }

    public GitHubWebhookIssueBuilder bodyText(final String bodyText) {
        this.bodyText = bodyText;
        return this;
    }

    public GitHubWebhookIssueBuilder timelineUrl(final String timelineUrl) {
        this.timelineUrl = timelineUrl;
        return this;
    }

    public GitHubWebhookIssueBuilder type(final GitHubWebhookIssueType type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookIssueBuilder repository(final GitHubWebhookRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookIssueBuilder performedViaGithubApp(final GitHubWebhookIntegration performedViaGithubApp) {
        this.performedViaGithubApp = performedViaGithubApp;
        return this;
    }

    public GitHubWebhookIssueBuilder authorAssociation(final GitHubWebhookIssueAuthorAssociation authorAssociation) {
        this.authorAssociation = authorAssociation;
        return this;
    }

    public GitHubWebhookIssueBuilder reactions(final GitHubWebhookReactions reactions) {
        this.reactions = reactions;
        return this;
    }

    public GitHubWebhookIssueBuilder subIssuesSummary(final GitHubWebhookSubIssuesSummary subIssuesSummary) {
        this.subIssuesSummary = subIssuesSummary;
        return this;
    }

    public GitHubWebhookIssueBuilder parentIssueUrl(final String parentIssueUrl) {
        this.parentIssueUrl = parentIssueUrl;
        return this;
    }

    public GitHubWebhookIssueBuilder pinnedComment(final GitHubWebhookIssueComment pinnedComment) {
        this.pinnedComment = pinnedComment;
        return this;
    }

    public GitHubWebhookIssueBuilder issueDependenciesSummary(final GitHubWebhookIssueDependenciesSummary issueDependenciesSummary) {
        this.issueDependenciesSummary = issueDependenciesSummary;
        return this;
    }

    public GitHubWebhookIssueBuilder issueFieldValues(final List<GitHubWebhookIssueFieldValue> issueFieldValues) {
        this.issueFieldValues = issueFieldValues;
        return this;
    }

    public GitHubWebhookIssue build() {
        return new GitHubWebhookIssue(id, nodeId, url, repositoryUrl, labelsUrl, commentsUrl, eventsUrl, htmlUrl, number, state, status, stateReason, title, body, user, labels, assignees, milestone, locked, activeLockReason, comments, pullRequest, closedAt, createdAt, updatedAt, draft, closedBy, bodyHtml, bodyText, timelineUrl, type, repository, performedViaGithubApp, authorAssociation, reactions, subIssuesSummary, parentIssueUrl, pinnedComment, issueDependenciesSummary, issueFieldValues);
    }
}
