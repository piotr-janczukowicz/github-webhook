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
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookMilestoneState;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookReactions;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSubIssuesSummary;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Generated
public final class GitHubWebhookIssuesLockedIssueBuilder {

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
    private List<@Nullable GitHubWebhookLabel> labels;
    private String labelsUrl;
    private boolean locked;
    private GitHubWebhookIssuesLockedIssueMilestone milestone;
    private String nodeId;
    private int number;
    private GitHubWebhookIssuesLockedIssuePerformedViaGithubApp performedViaGithubApp;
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
    private GitHubWebhookIssueType type;
    private String title;
    private Instant updatedAt;
    private String url;
    private GitHubWebhookUser user;

    private GitHubWebhookIssuesLockedIssueBuilder() {}

    public static GitHubWebhookIssuesLockedIssueBuilder builder() {
        return new GitHubWebhookIssuesLockedIssueBuilder();
    }

    public static GitHubWebhookIssuesLockedIssueBuilder builder(final GitHubWebhookIssuesLockedIssue from) {
        return new GitHubWebhookIssuesLockedIssueBuilder()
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
                .type(from.type())
                .title(from.title())
                .updatedAt(from.updatedAt())
                .url(from.url())
                .user(from.user());
    }

    public GitHubWebhookIssuesLockedIssueBuilder activeLockReason(final GitHubWebhookIssueActiveLockReason activeLockReason) {
        this.activeLockReason = activeLockReason;
        return this;
    }

    public GitHubWebhookIssuesLockedIssueBuilder assignee(final GitHubWebhookUser assignee) {
        this.assignee = assignee;
        return this;
    }

    public GitHubWebhookIssuesLockedIssueBuilder assignees(final List<@Nullable GitHubWebhookUser> assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitHubWebhookIssuesLockedIssueBuilder authorAssociation(final GitHubWebhookIssueAuthorAssociation authorAssociation) {
        this.authorAssociation = authorAssociation;
        return this;
    }

    public GitHubWebhookIssuesLockedIssueBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubWebhookIssuesLockedIssueBuilder closedAt(final Instant closedAt) {
        this.closedAt = closedAt;
        return this;
    }

    public GitHubWebhookIssuesLockedIssueBuilder comments(final int comments) {
        this.comments = comments;
        return this;
    }

    public GitHubWebhookIssuesLockedIssueBuilder commentsUrl(final String commentsUrl) {
        this.commentsUrl = commentsUrl;
        return this;
    }

    public GitHubWebhookIssuesLockedIssueBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookIssuesLockedIssueBuilder draft(final Boolean draft) {
        this.draft = draft;
        return this;
    }

    public GitHubWebhookIssuesLockedIssueBuilder eventsUrl(final String eventsUrl) {
        this.eventsUrl = eventsUrl;
        return this;
    }

    public GitHubWebhookIssuesLockedIssueBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookIssuesLockedIssueBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookIssuesLockedIssueBuilder labels(final List<@Nullable GitHubWebhookLabel> labels) {
        this.labels = labels;
        return this;
    }

    public GitHubWebhookIssuesLockedIssueBuilder labelsUrl(final String labelsUrl) {
        this.labelsUrl = labelsUrl;
        return this;
    }

    public GitHubWebhookIssuesLockedIssueBuilder locked(final boolean locked) {
        this.locked = locked;
        return this;
    }

    public GitHubWebhookIssuesLockedIssueBuilder milestone(final GitHubWebhookIssuesLockedIssueMilestone milestone) {
        this.milestone = milestone;
        return this;
    }

    public GitHubWebhookIssuesLockedIssueBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookIssuesLockedIssueBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubWebhookIssuesLockedIssueBuilder performedViaGithubApp(final GitHubWebhookIssuesLockedIssuePerformedViaGithubApp performedViaGithubApp) {
        this.performedViaGithubApp = performedViaGithubApp;
        return this;
    }

    public GitHubWebhookIssuesLockedIssueBuilder pullRequest(final GitHubWebhookIssuePullRequest pullRequest) {
        this.pullRequest = pullRequest;
        return this;
    }

    public GitHubWebhookIssuesLockedIssueBuilder reactions(final GitHubWebhookReactions reactions) {
        this.reactions = reactions;
        return this;
    }

    public GitHubWebhookIssuesLockedIssueBuilder repositoryUrl(final String repositoryUrl) {
        this.repositoryUrl = repositoryUrl;
        return this;
    }

    public GitHubWebhookIssuesLockedIssueBuilder pinnedComment(final GitHubWebhookIssueComment pinnedComment) {
        this.pinnedComment = pinnedComment;
        return this;
    }

    public GitHubWebhookIssuesLockedIssueBuilder subIssuesSummary(final GitHubWebhookSubIssuesSummary subIssuesSummary) {
        this.subIssuesSummary = subIssuesSummary;
        return this;
    }

    public GitHubWebhookIssuesLockedIssueBuilder issueDependenciesSummary(final GitHubWebhookIssueDependenciesSummary issueDependenciesSummary) {
        this.issueDependenciesSummary = issueDependenciesSummary;
        return this;
    }

    public GitHubWebhookIssuesLockedIssueBuilder issueFieldValues(final List<GitHubWebhookIssueFieldValue> issueFieldValues) {
        this.issueFieldValues = issueFieldValues;
        return this;
    }

    public GitHubWebhookIssuesLockedIssueBuilder status(final GitHubWebhookIssueStatus status) {
        this.status = status;
        return this;
    }

    public GitHubWebhookIssuesLockedIssueBuilder state(final GitHubWebhookMilestoneState state) {
        this.state = state;
        return this;
    }

    public GitHubWebhookIssuesLockedIssueBuilder stateReason(final String stateReason) {
        this.stateReason = stateReason;
        return this;
    }

    public GitHubWebhookIssuesLockedIssueBuilder timelineUrl(final String timelineUrl) {
        this.timelineUrl = timelineUrl;
        return this;
    }

    public GitHubWebhookIssuesLockedIssueBuilder type(final GitHubWebhookIssueType type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookIssuesLockedIssueBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubWebhookIssuesLockedIssueBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookIssuesLockedIssueBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookIssuesLockedIssueBuilder user(final GitHubWebhookUser user) {
        this.user = user;
        return this;
    }

    public GitHubWebhookIssuesLockedIssue build() {
        return new GitHubWebhookIssuesLockedIssue(activeLockReason, assignee, assignees, authorAssociation, body, closedAt, comments, commentsUrl, createdAt, draft, eventsUrl, htmlUrl, id, labels, labelsUrl, locked, milestone, nodeId, number, performedViaGithubApp, pullRequest, reactions, repositoryUrl, pinnedComment, subIssuesSummary, issueDependenciesSummary, issueFieldValues, status, state, stateReason, timelineUrl, type, title, updatedAt, url, user);
    }
}
