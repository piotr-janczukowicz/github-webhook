package io.github.piotr_janczukowicz.github.webhook.pullrequest;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookMilestoneState;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.time.Instant;

@Generated
public final class GitHubWebhookPullRequestLockedPullRequestMilestoneBuilder {

    private Instant closedAt;
    private int closedIssues;
    private Instant createdAt;
    private GitHubWebhookUser creator;
    private String description;
    private Instant dueOn;
    private String htmlUrl;
    private long id;
    private String labelsUrl;
    private String nodeId;
    private int number;
    private int openIssues;
    private GitHubWebhookMilestoneState state;
    private String title;
    private Instant updatedAt;
    private String url;

    private GitHubWebhookPullRequestLockedPullRequestMilestoneBuilder() {}

    public static GitHubWebhookPullRequestLockedPullRequestMilestoneBuilder builder() {
        return new GitHubWebhookPullRequestLockedPullRequestMilestoneBuilder();
    }

    public static GitHubWebhookPullRequestLockedPullRequestMilestoneBuilder builder(final GitHubWebhookPullRequestLockedPullRequestMilestone from) {
        return new GitHubWebhookPullRequestLockedPullRequestMilestoneBuilder()
                .closedAt(from.closedAt())
                .closedIssues(from.closedIssues())
                .createdAt(from.createdAt())
                .creator(from.creator())
                .description(from.description())
                .dueOn(from.dueOn())
                .htmlUrl(from.htmlUrl())
                .id(from.id())
                .labelsUrl(from.labelsUrl())
                .nodeId(from.nodeId())
                .number(from.number())
                .openIssues(from.openIssues())
                .state(from.state())
                .title(from.title())
                .updatedAt(from.updatedAt())
                .url(from.url());
    }

    public GitHubWebhookPullRequestLockedPullRequestMilestoneBuilder closedAt(final Instant closedAt) {
        this.closedAt = closedAt;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestMilestoneBuilder closedIssues(final int closedIssues) {
        this.closedIssues = closedIssues;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestMilestoneBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestMilestoneBuilder creator(final GitHubWebhookUser creator) {
        this.creator = creator;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestMilestoneBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestMilestoneBuilder dueOn(final Instant dueOn) {
        this.dueOn = dueOn;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestMilestoneBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestMilestoneBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestMilestoneBuilder labelsUrl(final String labelsUrl) {
        this.labelsUrl = labelsUrl;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestMilestoneBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestMilestoneBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestMilestoneBuilder openIssues(final int openIssues) {
        this.openIssues = openIssues;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestMilestoneBuilder state(final GitHubWebhookMilestoneState state) {
        this.state = state;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestMilestoneBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestMilestoneBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestMilestoneBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookPullRequestLockedPullRequestMilestone build() {
        return new GitHubWebhookPullRequestLockedPullRequestMilestone(closedAt, closedIssues, createdAt, creator, description, dueOn, htmlUrl, id, labelsUrl, nodeId, number, openIssues, state, title, updatedAt, url);
    }
}
