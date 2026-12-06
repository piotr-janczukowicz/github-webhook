package io.github.piotr_janczukowicz.github.webhook.issues;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueActiveLockReason;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueAuthorAssociation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueComment;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueDependenciesSummary;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueFieldValue;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssuePullRequest;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueStatus;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueType;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookLabel;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookMilestone;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookMilestoneState;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookReactions;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSubIssuesSummary;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Generated
public final class GitHubWebhookIssuesOpenedIssueBuilder {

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
    private GitHubWebhookMilestone milestone;
    private String nodeId;
    private int number;
    private GitHubWebhookIssuesEditedIssuePerformedViaGithubApp performedViaGithubApp;
    private GitHubWebhookIssuePullRequest pullRequest;
    private GitHubWebhookReactions reactions;
    private String repositoryUrl;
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
    private GitHubWebhookIssueComment pinnedComment;
    private GitHubWebhookUser user;

    private GitHubWebhookIssuesOpenedIssueBuilder() {}

    public static GitHubWebhookIssuesOpenedIssueBuilder builder() {
        return new GitHubWebhookIssuesOpenedIssueBuilder();
    }

    public static GitHubWebhookIssuesOpenedIssueBuilder builder(final GitHubWebhookIssuesOpenedIssue from) {
        return new GitHubWebhookIssuesOpenedIssueBuilder()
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
                .pinnedComment(from.pinnedComment())
                .user(from.user());
    }

    public GitHubWebhookIssuesOpenedIssueBuilder activeLockReason(final GitHubWebhookIssueActiveLockReason activeLockReason) {
        this.activeLockReason = activeLockReason;
        return this;
    }

    public GitHubWebhookIssuesOpenedIssueBuilder assignee(final GitHubWebhookUser assignee) {
        this.assignee = assignee;
        return this;
    }

    public GitHubWebhookIssuesOpenedIssueBuilder assignees(final List<@Nullable GitHubWebhookUser> assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitHubWebhookIssuesOpenedIssueBuilder authorAssociation(final GitHubWebhookIssueAuthorAssociation authorAssociation) {
        this.authorAssociation = authorAssociation;
        return this;
    }

    public GitHubWebhookIssuesOpenedIssueBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubWebhookIssuesOpenedIssueBuilder closedAt(final Instant closedAt) {
        this.closedAt = closedAt;
        return this;
    }

    public GitHubWebhookIssuesOpenedIssueBuilder comments(final int comments) {
        this.comments = comments;
        return this;
    }

    public GitHubWebhookIssuesOpenedIssueBuilder commentsUrl(final String commentsUrl) {
        this.commentsUrl = commentsUrl;
        return this;
    }

    public GitHubWebhookIssuesOpenedIssueBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookIssuesOpenedIssueBuilder draft(final Boolean draft) {
        this.draft = draft;
        return this;
    }

    public GitHubWebhookIssuesOpenedIssueBuilder eventsUrl(final String eventsUrl) {
        this.eventsUrl = eventsUrl;
        return this;
    }

    public GitHubWebhookIssuesOpenedIssueBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookIssuesOpenedIssueBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookIssuesOpenedIssueBuilder labels(final List<GitHubWebhookLabel> labels) {
        this.labels = labels;
        return this;
    }

    public GitHubWebhookIssuesOpenedIssueBuilder labelsUrl(final String labelsUrl) {
        this.labelsUrl = labelsUrl;
        return this;
    }

    public GitHubWebhookIssuesOpenedIssueBuilder locked(final Boolean locked) {
        this.locked = locked;
        return this;
    }

    public GitHubWebhookIssuesOpenedIssueBuilder milestone(final GitHubWebhookMilestone milestone) {
        this.milestone = milestone;
        return this;
    }

    public GitHubWebhookIssuesOpenedIssueBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookIssuesOpenedIssueBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubWebhookIssuesOpenedIssueBuilder performedViaGithubApp(final GitHubWebhookIssuesEditedIssuePerformedViaGithubApp performedViaGithubApp) {
        this.performedViaGithubApp = performedViaGithubApp;
        return this;
    }

    public GitHubWebhookIssuesOpenedIssueBuilder pullRequest(final GitHubWebhookIssuePullRequest pullRequest) {
        this.pullRequest = pullRequest;
        return this;
    }

    public GitHubWebhookIssuesOpenedIssueBuilder reactions(final GitHubWebhookReactions reactions) {
        this.reactions = reactions;
        return this;
    }

    public GitHubWebhookIssuesOpenedIssueBuilder repositoryUrl(final String repositoryUrl) {
        this.repositoryUrl = repositoryUrl;
        return this;
    }

    public GitHubWebhookIssuesOpenedIssueBuilder subIssuesSummary(final GitHubWebhookSubIssuesSummary subIssuesSummary) {
        this.subIssuesSummary = subIssuesSummary;
        return this;
    }

    public GitHubWebhookIssuesOpenedIssueBuilder issueDependenciesSummary(final GitHubWebhookIssueDependenciesSummary issueDependenciesSummary) {
        this.issueDependenciesSummary = issueDependenciesSummary;
        return this;
    }

    public GitHubWebhookIssuesOpenedIssueBuilder issueFieldValues(final List<GitHubWebhookIssueFieldValue> issueFieldValues) {
        this.issueFieldValues = issueFieldValues;
        return this;
    }

    public GitHubWebhookIssuesOpenedIssueBuilder status(final GitHubWebhookIssueStatus status) {
        this.status = status;
        return this;
    }

    public GitHubWebhookIssuesOpenedIssueBuilder state(final GitHubWebhookMilestoneState state) {
        this.state = state;
        return this;
    }

    public GitHubWebhookIssuesOpenedIssueBuilder stateReason(final String stateReason) {
        this.stateReason = stateReason;
        return this;
    }

    public GitHubWebhookIssuesOpenedIssueBuilder timelineUrl(final String timelineUrl) {
        this.timelineUrl = timelineUrl;
        return this;
    }

    public GitHubWebhookIssuesOpenedIssueBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubWebhookIssuesOpenedIssueBuilder type(final GitHubWebhookIssueType type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookIssuesOpenedIssueBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookIssuesOpenedIssueBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookIssuesOpenedIssueBuilder pinnedComment(final GitHubWebhookIssueComment pinnedComment) {
        this.pinnedComment = pinnedComment;
        return this;
    }

    public GitHubWebhookIssuesOpenedIssueBuilder user(final GitHubWebhookUser user) {
        this.user = user;
        return this;
    }

    public GitHubWebhookIssuesOpenedIssue build() {
        return new GitHubWebhookIssuesOpenedIssue(activeLockReason, assignee, assignees, authorAssociation, body, closedAt, comments, commentsUrl, createdAt, draft, eventsUrl, htmlUrl, id, labels, labelsUrl, locked, milestone, nodeId, number, performedViaGithubApp, pullRequest, reactions, repositoryUrl, subIssuesSummary, issueDependenciesSummary, issueFieldValues, status, state, stateReason, timelineUrl, title, type, updatedAt, url, pinnedComment, user);
    }
}
