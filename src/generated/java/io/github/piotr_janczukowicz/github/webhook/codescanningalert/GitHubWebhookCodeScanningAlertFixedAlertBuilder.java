package io.github.piotr_janczukowicz.github.webhook.codescanningalert;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubWebhookCodeScanningAlertFixedAlertBuilder {

    private List<GitHubWebhookSimpleUser> assignees;
    private Instant createdAt;
    private Instant dismissedAt;
    private GitHubWebhookUser dismissedBy;
    private String dismissedComment;
    private GitHubWebhookCodeScanningAlertAppearedInBranchAlertDismissedReason dismissedReason;
    private String htmlUrl;
    private String instancesUrl;
    private GitHubWebhookAlertInstance mostRecentInstance;
    private int number;
    private GitHubWebhookCodeScanningAlertFixedAlertRule rule;
    private GitHubWebhookCodeScanningAlertFixedAlertState state;
    private GitHubWebhookCodeScanningAlertFixedAlertTool tool;
    private String url;

    private GitHubWebhookCodeScanningAlertFixedAlertBuilder() {}

    public static GitHubWebhookCodeScanningAlertFixedAlertBuilder builder() {
        return new GitHubWebhookCodeScanningAlertFixedAlertBuilder();
    }

    public static GitHubWebhookCodeScanningAlertFixedAlertBuilder builder(final GitHubWebhookCodeScanningAlertFixedAlert from) {
        return new GitHubWebhookCodeScanningAlertFixedAlertBuilder()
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
                .url(from.url());
    }

    public GitHubWebhookCodeScanningAlertFixedAlertBuilder assignees(final List<GitHubWebhookSimpleUser> assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitHubWebhookCodeScanningAlertFixedAlertBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookCodeScanningAlertFixedAlertBuilder dismissedAt(final Instant dismissedAt) {
        this.dismissedAt = dismissedAt;
        return this;
    }

    public GitHubWebhookCodeScanningAlertFixedAlertBuilder dismissedBy(final GitHubWebhookUser dismissedBy) {
        this.dismissedBy = dismissedBy;
        return this;
    }

    public GitHubWebhookCodeScanningAlertFixedAlertBuilder dismissedComment(final String dismissedComment) {
        this.dismissedComment = dismissedComment;
        return this;
    }

    public GitHubWebhookCodeScanningAlertFixedAlertBuilder dismissedReason(final GitHubWebhookCodeScanningAlertAppearedInBranchAlertDismissedReason dismissedReason) {
        this.dismissedReason = dismissedReason;
        return this;
    }

    public GitHubWebhookCodeScanningAlertFixedAlertBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookCodeScanningAlertFixedAlertBuilder instancesUrl(final String instancesUrl) {
        this.instancesUrl = instancesUrl;
        return this;
    }

    public GitHubWebhookCodeScanningAlertFixedAlertBuilder mostRecentInstance(final GitHubWebhookAlertInstance mostRecentInstance) {
        this.mostRecentInstance = mostRecentInstance;
        return this;
    }

    public GitHubWebhookCodeScanningAlertFixedAlertBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubWebhookCodeScanningAlertFixedAlertBuilder rule(final GitHubWebhookCodeScanningAlertFixedAlertRule rule) {
        this.rule = rule;
        return this;
    }

    public GitHubWebhookCodeScanningAlertFixedAlertBuilder state(final GitHubWebhookCodeScanningAlertFixedAlertState state) {
        this.state = state;
        return this;
    }

    public GitHubWebhookCodeScanningAlertFixedAlertBuilder tool(final GitHubWebhookCodeScanningAlertFixedAlertTool tool) {
        this.tool = tool;
        return this;
    }

    public GitHubWebhookCodeScanningAlertFixedAlertBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookCodeScanningAlertFixedAlert build() {
        return new GitHubWebhookCodeScanningAlertFixedAlert(assignees, createdAt, dismissedAt, dismissedBy, dismissedComment, dismissedReason, htmlUrl, instancesUrl, mostRecentInstance, number, rule, state, tool, url);
    }
}
