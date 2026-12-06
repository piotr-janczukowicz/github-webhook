package io.github.piotr_janczukowicz.github.webhook.codescanningalert;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubWebhookCodeScanningAlertCreatedAlertBuilder {

    private Instant createdAt;
    private String dismissedComment;
    private String htmlUrl;
    private String instancesUrl;
    private GitHubWebhookAlertInstance mostRecentInstance;
    private int number;
    private GitHubWebhookCodeScanningAlertFixedAlertRule rule;
    private GitHubWebhookCodeScanningAlertCreatedAlertState state;
    private GitHubWebhookCodeScanningAlertFixedAlertTool tool;
    private Instant updatedAt;
    private String url;
    private List<GitHubWebhookSimpleUser> assignees;

    private GitHubWebhookCodeScanningAlertCreatedAlertBuilder() {}

    public static GitHubWebhookCodeScanningAlertCreatedAlertBuilder builder() {
        return new GitHubWebhookCodeScanningAlertCreatedAlertBuilder();
    }

    public static GitHubWebhookCodeScanningAlertCreatedAlertBuilder builder(final GitHubWebhookCodeScanningAlertCreatedAlert from) {
        return new GitHubWebhookCodeScanningAlertCreatedAlertBuilder()
                .createdAt(from.createdAt())
                .dismissedComment(from.dismissedComment())
                .htmlUrl(from.htmlUrl())
                .instancesUrl(from.instancesUrl())
                .mostRecentInstance(from.mostRecentInstance())
                .number(from.number())
                .rule(from.rule())
                .state(from.state())
                .tool(from.tool())
                .updatedAt(from.updatedAt())
                .url(from.url())
                .assignees(from.assignees());
    }

    public GitHubWebhookCodeScanningAlertCreatedAlertBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookCodeScanningAlertCreatedAlertBuilder dismissedComment(final String dismissedComment) {
        this.dismissedComment = dismissedComment;
        return this;
    }

    public GitHubWebhookCodeScanningAlertCreatedAlertBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookCodeScanningAlertCreatedAlertBuilder instancesUrl(final String instancesUrl) {
        this.instancesUrl = instancesUrl;
        return this;
    }

    public GitHubWebhookCodeScanningAlertCreatedAlertBuilder mostRecentInstance(final GitHubWebhookAlertInstance mostRecentInstance) {
        this.mostRecentInstance = mostRecentInstance;
        return this;
    }

    public GitHubWebhookCodeScanningAlertCreatedAlertBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubWebhookCodeScanningAlertCreatedAlertBuilder rule(final GitHubWebhookCodeScanningAlertFixedAlertRule rule) {
        this.rule = rule;
        return this;
    }

    public GitHubWebhookCodeScanningAlertCreatedAlertBuilder state(final GitHubWebhookCodeScanningAlertCreatedAlertState state) {
        this.state = state;
        return this;
    }

    public GitHubWebhookCodeScanningAlertCreatedAlertBuilder tool(final GitHubWebhookCodeScanningAlertFixedAlertTool tool) {
        this.tool = tool;
        return this;
    }

    public GitHubWebhookCodeScanningAlertCreatedAlertBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookCodeScanningAlertCreatedAlertBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookCodeScanningAlertCreatedAlertBuilder assignees(final List<GitHubWebhookSimpleUser> assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitHubWebhookCodeScanningAlertCreatedAlert build() {
        return new GitHubWebhookCodeScanningAlertCreatedAlert(createdAt, dismissedComment, htmlUrl, instancesUrl, mostRecentInstance, number, rule, state, tool, updatedAt, url, assignees);
    }
}
