package io.github.piotr_janczukowicz.github.webhook.issues;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueActiveLockReason;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueAssignee;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueAuthorAssociation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueComment;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueDependenciesSummary;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueFieldValue;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssuePullRequest;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueStatus;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueType;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssuesEditedIssueAssignee;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookMilestone;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookMilestoneState;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPullRequestLabeledLabel;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookReactions;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSubIssuesSummary;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUserWithoutViewType;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Generated
public final class GitHubWebhookIssuesReopenedIssueBuilder {

    private GitHubWebhookIssueActiveLockReason activeLockReason;
    private GitHubWebhookUserWithoutViewType assignee;
    private List<@Nullable GitHubWebhookIssuesEditedIssueAssignee> assignees;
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
    private List<@Nullable GitHubWebhookPullRequestLabeledLabel> labels;
    private String labelsUrl;
    private Boolean locked;
    private GitHubWebhookMilestone milestone;
    private String nodeId;
    private int number;
    private GitHubWebhookIssuesReopenedIssuePerformedViaGithubApp performedViaGithubApp;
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
    private Instant updatedAt;
    private String url;
    private GitHubWebhookIssueAssignee user;
    private GitHubWebhookIssueType type;

    private GitHubWebhookIssuesReopenedIssueBuilder() {}

    public static GitHubWebhookIssuesReopenedIssueBuilder builder() {
        return new GitHubWebhookIssuesReopenedIssueBuilder();
    }

    public static GitHubWebhookIssuesReopenedIssueBuilder builder(final GitHubWebhookIssuesReopenedIssue from) {
        return new GitHubWebhookIssuesReopenedIssueBuilder()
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
                .updatedAt(from.updatedAt())
                .url(from.url())
                .user(from.user())
                .type(from.type());
    }

    public GitHubWebhookIssuesReopenedIssueBuilder activeLockReason(final GitHubWebhookIssueActiveLockReason activeLockReason) {
        this.activeLockReason = activeLockReason;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssueBuilder assignee(final GitHubWebhookUserWithoutViewType assignee) {
        this.assignee = assignee;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssueBuilder assignees(final List<@Nullable GitHubWebhookIssuesEditedIssueAssignee> assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssueBuilder authorAssociation(final GitHubWebhookIssueAuthorAssociation authorAssociation) {
        this.authorAssociation = authorAssociation;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssueBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssueBuilder closedAt(final Instant closedAt) {
        this.closedAt = closedAt;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssueBuilder comments(final int comments) {
        this.comments = comments;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssueBuilder commentsUrl(final String commentsUrl) {
        this.commentsUrl = commentsUrl;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssueBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssueBuilder draft(final Boolean draft) {
        this.draft = draft;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssueBuilder eventsUrl(final String eventsUrl) {
        this.eventsUrl = eventsUrl;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssueBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssueBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssueBuilder labels(final List<@Nullable GitHubWebhookPullRequestLabeledLabel> labels) {
        this.labels = labels;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssueBuilder labelsUrl(final String labelsUrl) {
        this.labelsUrl = labelsUrl;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssueBuilder locked(final Boolean locked) {
        this.locked = locked;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssueBuilder milestone(final GitHubWebhookMilestone milestone) {
        this.milestone = milestone;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssueBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssueBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssueBuilder performedViaGithubApp(final GitHubWebhookIssuesReopenedIssuePerformedViaGithubApp performedViaGithubApp) {
        this.performedViaGithubApp = performedViaGithubApp;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssueBuilder pullRequest(final GitHubWebhookIssuePullRequest pullRequest) {
        this.pullRequest = pullRequest;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssueBuilder reactions(final GitHubWebhookReactions reactions) {
        this.reactions = reactions;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssueBuilder repositoryUrl(final String repositoryUrl) {
        this.repositoryUrl = repositoryUrl;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssueBuilder pinnedComment(final GitHubWebhookIssueComment pinnedComment) {
        this.pinnedComment = pinnedComment;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssueBuilder subIssuesSummary(final GitHubWebhookSubIssuesSummary subIssuesSummary) {
        this.subIssuesSummary = subIssuesSummary;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssueBuilder issueDependenciesSummary(final GitHubWebhookIssueDependenciesSummary issueDependenciesSummary) {
        this.issueDependenciesSummary = issueDependenciesSummary;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssueBuilder issueFieldValues(final List<GitHubWebhookIssueFieldValue> issueFieldValues) {
        this.issueFieldValues = issueFieldValues;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssueBuilder status(final GitHubWebhookIssueStatus status) {
        this.status = status;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssueBuilder state(final GitHubWebhookMilestoneState state) {
        this.state = state;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssueBuilder stateReason(final String stateReason) {
        this.stateReason = stateReason;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssueBuilder timelineUrl(final String timelineUrl) {
        this.timelineUrl = timelineUrl;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssueBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssueBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssueBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssueBuilder user(final GitHubWebhookIssueAssignee user) {
        this.user = user;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssueBuilder type(final GitHubWebhookIssueType type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookIssuesReopenedIssue build() {
        return new GitHubWebhookIssuesReopenedIssue(activeLockReason, assignee, assignees, authorAssociation, body, closedAt, comments, commentsUrl, createdAt, draft, eventsUrl, htmlUrl, id, labels, labelsUrl, locked, milestone, nodeId, number, performedViaGithubApp, pullRequest, reactions, repositoryUrl, pinnedComment, subIssuesSummary, issueDependenciesSummary, issueFieldValues, status, state, stateReason, timelineUrl, title, updatedAt, url, user, type);
    }
}
