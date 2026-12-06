package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubWebhookPullRequestMilestoneBuilder {

    private String url;
    private String htmlUrl;
    private String labelsUrl;
    private long id;
    private String nodeId;
    private int number;
    private GitHubWebhookMilestoneState state;
    private String title;
    private String description;
    private GitHubWebhookSimpleUser creator;
    private int openIssues;
    private int closedIssues;
    private Instant createdAt;
    private Instant updatedAt;
    private Instant closedAt;
    private Instant dueOn;

    private GitHubWebhookPullRequestMilestoneBuilder() {}

    public static GitHubWebhookPullRequestMilestoneBuilder builder() {
        return new GitHubWebhookPullRequestMilestoneBuilder();
    }

    public static GitHubWebhookPullRequestMilestoneBuilder builder(final GitHubWebhookPullRequestMilestone from) {
        return new GitHubWebhookPullRequestMilestoneBuilder()
                .url(from.url())
                .htmlUrl(from.htmlUrl())
                .labelsUrl(from.labelsUrl())
                .id(from.id())
                .nodeId(from.nodeId())
                .number(from.number())
                .state(from.state())
                .title(from.title())
                .description(from.description())
                .creator(from.creator())
                .openIssues(from.openIssues())
                .closedIssues(from.closedIssues())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .closedAt(from.closedAt())
                .dueOn(from.dueOn());
    }

    public GitHubWebhookPullRequestMilestoneBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookPullRequestMilestoneBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookPullRequestMilestoneBuilder labelsUrl(final String labelsUrl) {
        this.labelsUrl = labelsUrl;
        return this;
    }

    public GitHubWebhookPullRequestMilestoneBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookPullRequestMilestoneBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookPullRequestMilestoneBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubWebhookPullRequestMilestoneBuilder state(final GitHubWebhookMilestoneState state) {
        this.state = state;
        return this;
    }

    public GitHubWebhookPullRequestMilestoneBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubWebhookPullRequestMilestoneBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookPullRequestMilestoneBuilder creator(final GitHubWebhookSimpleUser creator) {
        this.creator = creator;
        return this;
    }

    public GitHubWebhookPullRequestMilestoneBuilder openIssues(final int openIssues) {
        this.openIssues = openIssues;
        return this;
    }

    public GitHubWebhookPullRequestMilestoneBuilder closedIssues(final int closedIssues) {
        this.closedIssues = closedIssues;
        return this;
    }

    public GitHubWebhookPullRequestMilestoneBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookPullRequestMilestoneBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookPullRequestMilestoneBuilder closedAt(final Instant closedAt) {
        this.closedAt = closedAt;
        return this;
    }

    public GitHubWebhookPullRequestMilestoneBuilder dueOn(final Instant dueOn) {
        this.dueOn = dueOn;
        return this;
    }

    public GitHubWebhookPullRequestMilestone build() {
        return new GitHubWebhookPullRequestMilestone(url, htmlUrl, labelsUrl, id, nodeId, number, state, title, description, creator, openIssues, closedIssues, createdAt, updatedAt, closedAt, dueOn);
    }
}
