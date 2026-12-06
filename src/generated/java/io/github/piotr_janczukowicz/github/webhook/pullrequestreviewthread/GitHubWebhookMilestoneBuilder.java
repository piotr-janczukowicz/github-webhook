package io.github.piotr_janczukowicz.github.webhook.pullrequestreviewthread;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookMilestoneState;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.time.Instant;

@Generated
public final class GitHubWebhookMilestoneBuilder {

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

    private GitHubWebhookMilestoneBuilder() {}

    public static GitHubWebhookMilestoneBuilder builder() {
        return new GitHubWebhookMilestoneBuilder();
    }

    public static GitHubWebhookMilestoneBuilder builder(final GitHubWebhookMilestone from) {
        return new GitHubWebhookMilestoneBuilder()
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

    public GitHubWebhookMilestoneBuilder closedAt(final Instant closedAt) {
        this.closedAt = closedAt;
        return this;
    }

    public GitHubWebhookMilestoneBuilder closedIssues(final int closedIssues) {
        this.closedIssues = closedIssues;
        return this;
    }

    public GitHubWebhookMilestoneBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookMilestoneBuilder creator(final GitHubWebhookUser creator) {
        this.creator = creator;
        return this;
    }

    public GitHubWebhookMilestoneBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookMilestoneBuilder dueOn(final Instant dueOn) {
        this.dueOn = dueOn;
        return this;
    }

    public GitHubWebhookMilestoneBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookMilestoneBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookMilestoneBuilder labelsUrl(final String labelsUrl) {
        this.labelsUrl = labelsUrl;
        return this;
    }

    public GitHubWebhookMilestoneBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookMilestoneBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubWebhookMilestoneBuilder openIssues(final int openIssues) {
        this.openIssues = openIssues;
        return this;
    }

    public GitHubWebhookMilestoneBuilder state(final GitHubWebhookMilestoneState state) {
        this.state = state;
        return this;
    }

    public GitHubWebhookMilestoneBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubWebhookMilestoneBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookMilestoneBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookMilestone build() {
        return new GitHubWebhookMilestone(closedAt, closedIssues, createdAt, creator, description, dueOn, htmlUrl, id, labelsUrl, nodeId, number, openIssues, state, title, updatedAt, url);
    }
}
