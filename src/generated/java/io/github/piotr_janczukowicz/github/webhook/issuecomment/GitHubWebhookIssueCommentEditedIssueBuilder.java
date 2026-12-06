package io.github.piotr_janczukowicz.github.webhook.issuecomment;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueActiveLockReason;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueAssignee;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueAuthorAssociation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueDependenciesSummary;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssuePullRequest;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueReactions;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueType;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookLabel;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookMilestone;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookMilestoneState;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSubIssuesSummary;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Generated
public final class GitHubWebhookIssueCommentEditedIssueBuilder {

    private GitHubWebhookIssueActiveLockReason activeLockReason;
    private GitHubWebhookIssueAssignee assignee;
    private List<@Nullable GitHubWebhookIssueAssignee> assignees;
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
    private boolean locked;
    private GitHubWebhookMilestone milestone;
    private String nodeId;
    private int number;
    private GitHubWebhookIssueCommentEditedIssuePerformedViaGithubApp performedViaGithubApp;
    private GitHubWebhookIssuePullRequest pullRequest;
    private GitHubWebhookIssueReactions reactions;
    private String repositoryUrl;
    private GitHubWebhookSubIssuesSummary subIssuesSummary;
    private GitHubWebhookIssueDependenciesSummary issueDependenciesSummary;
    private GitHubWebhookMilestoneState state;
    private String stateReason;
    private String timelineUrl;
    private String title;
    private GitHubWebhookIssueType type;
    private Instant updatedAt;
    private String url;
    private GitHubWebhookIssueAssignee user;

    private GitHubWebhookIssueCommentEditedIssueBuilder() {}

    public static GitHubWebhookIssueCommentEditedIssueBuilder builder() {
        return new GitHubWebhookIssueCommentEditedIssueBuilder();
    }

    public static GitHubWebhookIssueCommentEditedIssueBuilder builder(final GitHubWebhookIssueCommentEditedIssue from) {
        return new GitHubWebhookIssueCommentEditedIssueBuilder()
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
                .state(from.state())
                .stateReason(from.stateReason())
                .timelineUrl(from.timelineUrl())
                .title(from.title())
                .type(from.type())
                .updatedAt(from.updatedAt())
                .url(from.url())
                .user(from.user());
    }

    public GitHubWebhookIssueCommentEditedIssueBuilder activeLockReason(final GitHubWebhookIssueActiveLockReason activeLockReason) {
        this.activeLockReason = activeLockReason;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssueBuilder assignee(final GitHubWebhookIssueAssignee assignee) {
        this.assignee = assignee;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssueBuilder assignees(final List<@Nullable GitHubWebhookIssueAssignee> assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssueBuilder authorAssociation(final GitHubWebhookIssueAuthorAssociation authorAssociation) {
        this.authorAssociation = authorAssociation;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssueBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssueBuilder closedAt(final Instant closedAt) {
        this.closedAt = closedAt;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssueBuilder comments(final int comments) {
        this.comments = comments;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssueBuilder commentsUrl(final String commentsUrl) {
        this.commentsUrl = commentsUrl;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssueBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssueBuilder draft(final Boolean draft) {
        this.draft = draft;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssueBuilder eventsUrl(final String eventsUrl) {
        this.eventsUrl = eventsUrl;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssueBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssueBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssueBuilder labels(final List<GitHubWebhookLabel> labels) {
        this.labels = labels;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssueBuilder labelsUrl(final String labelsUrl) {
        this.labelsUrl = labelsUrl;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssueBuilder locked(final boolean locked) {
        this.locked = locked;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssueBuilder milestone(final GitHubWebhookMilestone milestone) {
        this.milestone = milestone;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssueBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssueBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssueBuilder performedViaGithubApp(final GitHubWebhookIssueCommentEditedIssuePerformedViaGithubApp performedViaGithubApp) {
        this.performedViaGithubApp = performedViaGithubApp;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssueBuilder pullRequest(final GitHubWebhookIssuePullRequest pullRequest) {
        this.pullRequest = pullRequest;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssueBuilder reactions(final GitHubWebhookIssueReactions reactions) {
        this.reactions = reactions;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssueBuilder repositoryUrl(final String repositoryUrl) {
        this.repositoryUrl = repositoryUrl;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssueBuilder subIssuesSummary(final GitHubWebhookSubIssuesSummary subIssuesSummary) {
        this.subIssuesSummary = subIssuesSummary;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssueBuilder issueDependenciesSummary(final GitHubWebhookIssueDependenciesSummary issueDependenciesSummary) {
        this.issueDependenciesSummary = issueDependenciesSummary;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssueBuilder state(final GitHubWebhookMilestoneState state) {
        this.state = state;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssueBuilder stateReason(final String stateReason) {
        this.stateReason = stateReason;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssueBuilder timelineUrl(final String timelineUrl) {
        this.timelineUrl = timelineUrl;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssueBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssueBuilder type(final GitHubWebhookIssueType type) {
        this.type = type;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssueBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssueBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssueBuilder user(final GitHubWebhookIssueAssignee user) {
        this.user = user;
        return this;
    }

    public GitHubWebhookIssueCommentEditedIssue build() {
        return new GitHubWebhookIssueCommentEditedIssue(activeLockReason, assignee, assignees, authorAssociation, body, closedAt, comments, commentsUrl, createdAt, draft, eventsUrl, htmlUrl, id, labels, labelsUrl, locked, milestone, nodeId, number, performedViaGithubApp, pullRequest, reactions, repositoryUrl, subIssuesSummary, issueDependenciesSummary, state, stateReason, timelineUrl, title, type, updatedAt, url, user);
    }
}
