package io.github.piotr_janczukowicz.github.webhook.issues;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookMilestoneState;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.time.Instant;

@Generated
public final class GitHubWebhookIssuesLockedIssueMilestoneBuilder {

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

    private GitHubWebhookIssuesLockedIssueMilestoneBuilder() {}

    public static GitHubWebhookIssuesLockedIssueMilestoneBuilder builder() {
        return new GitHubWebhookIssuesLockedIssueMilestoneBuilder();
    }

    public static GitHubWebhookIssuesLockedIssueMilestoneBuilder builder(final GitHubWebhookIssuesLockedIssueMilestone from) {
        return new GitHubWebhookIssuesLockedIssueMilestoneBuilder()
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

    public GitHubWebhookIssuesLockedIssueMilestoneBuilder closedAt(final Instant closedAt) {
        this.closedAt = closedAt;
        return this;
    }

    public GitHubWebhookIssuesLockedIssueMilestoneBuilder closedIssues(final int closedIssues) {
        this.closedIssues = closedIssues;
        return this;
    }

    public GitHubWebhookIssuesLockedIssueMilestoneBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookIssuesLockedIssueMilestoneBuilder creator(final GitHubWebhookUser creator) {
        this.creator = creator;
        return this;
    }

    public GitHubWebhookIssuesLockedIssueMilestoneBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookIssuesLockedIssueMilestoneBuilder dueOn(final Instant dueOn) {
        this.dueOn = dueOn;
        return this;
    }

    public GitHubWebhookIssuesLockedIssueMilestoneBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookIssuesLockedIssueMilestoneBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookIssuesLockedIssueMilestoneBuilder labelsUrl(final String labelsUrl) {
        this.labelsUrl = labelsUrl;
        return this;
    }

    public GitHubWebhookIssuesLockedIssueMilestoneBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookIssuesLockedIssueMilestoneBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubWebhookIssuesLockedIssueMilestoneBuilder openIssues(final int openIssues) {
        this.openIssues = openIssues;
        return this;
    }

    public GitHubWebhookIssuesLockedIssueMilestoneBuilder state(final GitHubWebhookMilestoneState state) {
        this.state = state;
        return this;
    }

    public GitHubWebhookIssuesLockedIssueMilestoneBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubWebhookIssuesLockedIssueMilestoneBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookIssuesLockedIssueMilestoneBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookIssuesLockedIssueMilestone build() {
        return new GitHubWebhookIssuesLockedIssueMilestone(closedAt, closedIssues, createdAt, creator, description, dueOn, htmlUrl, id, labelsUrl, nodeId, number, openIssues, state, title, updatedAt, url);
    }
}
