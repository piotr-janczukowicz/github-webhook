package io.github.piotr_janczukowicz.github.webhook.codescanningalert;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@Generated
public final class GitHubWebhookCodeScanningAlertReopenedAlertBuilder {

    private List<GitHubWebhookSimpleUser> assignees;
    private Instant createdAt;
    private Instant dismissedAt;
    private Map<String, Object> dismissedBy;
    private String dismissedComment;
    private GitHubWebhookCodeScanningAlertReopenedAlertDismissedReason dismissedReason;
    private String htmlUrl;
    private String instancesUrl;
    private GitHubWebhookAlertInstance mostRecentInstance;
    private int number;
    private GitHubWebhookCodeScanningAlertFixedAlertRule rule;
    private GitHubWebhookAlertInstanceState state;
    private GitHubWebhookCodeScanningAlertFixedAlertTool tool;
    private Instant updatedAt;
    private String url;

    private GitHubWebhookCodeScanningAlertReopenedAlertBuilder() {}

    public static GitHubWebhookCodeScanningAlertReopenedAlertBuilder builder() {
        return new GitHubWebhookCodeScanningAlertReopenedAlertBuilder();
    }

    public static GitHubWebhookCodeScanningAlertReopenedAlertBuilder builder(final GitHubWebhookCodeScanningAlertReopenedAlert from) {
        return new GitHubWebhookCodeScanningAlertReopenedAlertBuilder()
                .assignees(from.assignees())
                .createdAt(from.createdAt())
                .dismissedAt(from.dismissedAt())
                .dismissedBy(from.dismissedBy())
                .dismissedComment(from.dismissedComment())
                .dismissedReason(from.dismissedReason())
                .htmlUrl(from.htmlUrl())
                .instancesUrl(from.instancesUrl())
                .mostRecentInstance(from.mostRecentInstance())
                .number(from.number())
                .rule(from.rule())
                .state(from.state())
                .tool(from.tool())
                .updatedAt(from.updatedAt())
                .url(from.url());
    }

    public GitHubWebhookCodeScanningAlertReopenedAlertBuilder assignees(final List<GitHubWebhookSimpleUser> assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitHubWebhookCodeScanningAlertReopenedAlertBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookCodeScanningAlertReopenedAlertBuilder dismissedAt(final Instant dismissedAt) {
        this.dismissedAt = dismissedAt;
        return this;
    }

    public GitHubWebhookCodeScanningAlertReopenedAlertBuilder dismissedBy(final Map<String, Object> dismissedBy) {
        this.dismissedBy = dismissedBy;
        return this;
    }

    public GitHubWebhookCodeScanningAlertReopenedAlertBuilder dismissedComment(final String dismissedComment) {
        this.dismissedComment = dismissedComment;
        return this;
    }

    public GitHubWebhookCodeScanningAlertReopenedAlertBuilder dismissedReason(final GitHubWebhookCodeScanningAlertReopenedAlertDismissedReason dismissedReason) {
        this.dismissedReason = dismissedReason;
        return this;
    }

    public GitHubWebhookCodeScanningAlertReopenedAlertBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookCodeScanningAlertReopenedAlertBuilder instancesUrl(final String instancesUrl) {
        this.instancesUrl = instancesUrl;
        return this;
    }

    public GitHubWebhookCodeScanningAlertReopenedAlertBuilder mostRecentInstance(final GitHubWebhookAlertInstance mostRecentInstance) {
        this.mostRecentInstance = mostRecentInstance;
        return this;
    }

    public GitHubWebhookCodeScanningAlertReopenedAlertBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubWebhookCodeScanningAlertReopenedAlertBuilder rule(final GitHubWebhookCodeScanningAlertFixedAlertRule rule) {
        this.rule = rule;
        return this;
    }

    public GitHubWebhookCodeScanningAlertReopenedAlertBuilder state(final GitHubWebhookAlertInstanceState state) {
        this.state = state;
        return this;
    }

    public GitHubWebhookCodeScanningAlertReopenedAlertBuilder tool(final GitHubWebhookCodeScanningAlertFixedAlertTool tool) {
        this.tool = tool;
        return this;
    }

    public GitHubWebhookCodeScanningAlertReopenedAlertBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookCodeScanningAlertReopenedAlertBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookCodeScanningAlertReopenedAlert build() {
        return new GitHubWebhookCodeScanningAlertReopenedAlert(assignees, createdAt, dismissedAt, dismissedBy, dismissedComment, dismissedReason, htmlUrl, instancesUrl, mostRecentInstance, number, rule, state, tool, updatedAt, url);
    }
}
