package io.github.piotr_janczukowicz.github.webhook.milestone;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookMilestoneState;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.time.Instant;

@Generated
public final class GitHubWebhookMilestoneOpenedMilestoneBuilder {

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

    private GitHubWebhookMilestoneOpenedMilestoneBuilder() {}

    public static GitHubWebhookMilestoneOpenedMilestoneBuilder builder() {
        return new GitHubWebhookMilestoneOpenedMilestoneBuilder();
    }

    public static GitHubWebhookMilestoneOpenedMilestoneBuilder builder(final GitHubWebhookMilestoneOpenedMilestone from) {
        return new GitHubWebhookMilestoneOpenedMilestoneBuilder()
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

    public GitHubWebhookMilestoneOpenedMilestoneBuilder closedAt(final Instant closedAt) {
        this.closedAt = closedAt;
        return this;
    }

    public GitHubWebhookMilestoneOpenedMilestoneBuilder closedIssues(final int closedIssues) {
        this.closedIssues = closedIssues;
        return this;
    }

    public GitHubWebhookMilestoneOpenedMilestoneBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookMilestoneOpenedMilestoneBuilder creator(final GitHubWebhookUser creator) {
        this.creator = creator;
        return this;
    }

    public GitHubWebhookMilestoneOpenedMilestoneBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookMilestoneOpenedMilestoneBuilder dueOn(final Instant dueOn) {
        this.dueOn = dueOn;
        return this;
    }

    public GitHubWebhookMilestoneOpenedMilestoneBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookMilestoneOpenedMilestoneBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookMilestoneOpenedMilestoneBuilder labelsUrl(final String labelsUrl) {
        this.labelsUrl = labelsUrl;
        return this;
    }

    public GitHubWebhookMilestoneOpenedMilestoneBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookMilestoneOpenedMilestoneBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubWebhookMilestoneOpenedMilestoneBuilder openIssues(final int openIssues) {
        this.openIssues = openIssues;
        return this;
    }

    public GitHubWebhookMilestoneOpenedMilestoneBuilder state(final GitHubWebhookMilestoneState state) {
        this.state = state;
        return this;
    }

    public GitHubWebhookMilestoneOpenedMilestoneBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubWebhookMilestoneOpenedMilestoneBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookMilestoneOpenedMilestoneBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookMilestoneOpenedMilestone build() {
        return new GitHubWebhookMilestoneOpenedMilestone(closedAt, closedIssues, createdAt, creator, description, dueOn, htmlUrl, id, labelsUrl, nodeId, number, openIssues, state, title, updatedAt, url);
    }
}
