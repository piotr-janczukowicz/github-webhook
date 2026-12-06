package io.github.piotr_janczukowicz.github.webhook.pullrequestreview;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookMilestoneState;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.time.Instant;

@Generated
public final class GitHubWebhookSimplePullRequestMilestoneBuilder {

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

    private GitHubWebhookSimplePullRequestMilestoneBuilder() {}

    public static GitHubWebhookSimplePullRequestMilestoneBuilder builder() {
        return new GitHubWebhookSimplePullRequestMilestoneBuilder();
    }

    public static GitHubWebhookSimplePullRequestMilestoneBuilder builder(final GitHubWebhookSimplePullRequestMilestone from) {
        return new GitHubWebhookSimplePullRequestMilestoneBuilder()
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

    public GitHubWebhookSimplePullRequestMilestoneBuilder closedAt(final Instant closedAt) {
        this.closedAt = closedAt;
        return this;
    }

    public GitHubWebhookSimplePullRequestMilestoneBuilder closedIssues(final int closedIssues) {
        this.closedIssues = closedIssues;
        return this;
    }

    public GitHubWebhookSimplePullRequestMilestoneBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookSimplePullRequestMilestoneBuilder creator(final GitHubWebhookUser creator) {
        this.creator = creator;
        return this;
    }

    public GitHubWebhookSimplePullRequestMilestoneBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookSimplePullRequestMilestoneBuilder dueOn(final Instant dueOn) {
        this.dueOn = dueOn;
        return this;
    }

    public GitHubWebhookSimplePullRequestMilestoneBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookSimplePullRequestMilestoneBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookSimplePullRequestMilestoneBuilder labelsUrl(final String labelsUrl) {
        this.labelsUrl = labelsUrl;
        return this;
    }

    public GitHubWebhookSimplePullRequestMilestoneBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookSimplePullRequestMilestoneBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubWebhookSimplePullRequestMilestoneBuilder openIssues(final int openIssues) {
        this.openIssues = openIssues;
        return this;
    }

    public GitHubWebhookSimplePullRequestMilestoneBuilder state(final GitHubWebhookMilestoneState state) {
        this.state = state;
        return this;
    }

    public GitHubWebhookSimplePullRequestMilestoneBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubWebhookSimplePullRequestMilestoneBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookSimplePullRequestMilestoneBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookSimplePullRequestMilestone build() {
        return new GitHubWebhookSimplePullRequestMilestone(closedAt, closedIssues, createdAt, creator, description, dueOn, htmlUrl, id, labelsUrl, nodeId, number, openIssues, state, title, updatedAt, url);
    }
}
