package io.github.piotr_janczukowicz.github.webhook.codescanningalert;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubWebhookCodeScanningAlertClosedByUserAlertBuilder {

    private List<GitHubWebhookSimpleUser> assignees;
    private Instant createdAt;
    private Instant dismissedAt;
    private GitHubWebhookUser dismissedBy;
    private String dismissedComment;
    private GitHubWebhookCodeScanningAlertAppearedInBranchAlertDismissedReason dismissedReason;
    private String htmlUrl;
    private GitHubWebhookAlertInstance mostRecentInstance;
    private int number;
    private GitHubWebhookCodeScanningAlertFixedAlertRule rule;
    private GitHubWebhookCodeScanningAlertClosedByUserAlertState state;
    private GitHubWebhookCodeScanningAlertFixedAlertTool tool;
    private String url;
    private GitHubWebhookUser dismissalApprovedBy;

    private GitHubWebhookCodeScanningAlertClosedByUserAlertBuilder() {}

    public static GitHubWebhookCodeScanningAlertClosedByUserAlertBuilder builder() {
        return new GitHubWebhookCodeScanningAlertClosedByUserAlertBuilder();
    }

    public static GitHubWebhookCodeScanningAlertClosedByUserAlertBuilder builder(final GitHubWebhookCodeScanningAlertClosedByUserAlert from) {
        return new GitHubWebhookCodeScanningAlertClosedByUserAlertBuilder()
                .assignees(from.assignees())
                .createdAt(from.createdAt())
                .dismissedAt(from.dismissedAt())
                .dismissedBy(from.dismissedBy())
                .dismissedComment(from.dismissedComment())
                .dismissedReason(from.dismissedReason())
                .htmlUrl(from.htmlUrl())
                .mostRecentInstance(from.mostRecentInstance())
                .number(from.number())
                .rule(from.rule())
                .state(from.state())
                .tool(from.tool())
                .url(from.url())
                .dismissalApprovedBy(from.dismissalApprovedBy());
    }

    public GitHubWebhookCodeScanningAlertClosedByUserAlertBuilder assignees(final List<GitHubWebhookSimpleUser> assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitHubWebhookCodeScanningAlertClosedByUserAlertBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookCodeScanningAlertClosedByUserAlertBuilder dismissedAt(final Instant dismissedAt) {
        this.dismissedAt = dismissedAt;
        return this;
    }

    public GitHubWebhookCodeScanningAlertClosedByUserAlertBuilder dismissedBy(final GitHubWebhookUser dismissedBy) {
        this.dismissedBy = dismissedBy;
        return this;
    }

    public GitHubWebhookCodeScanningAlertClosedByUserAlertBuilder dismissedComment(final String dismissedComment) {
        this.dismissedComment = dismissedComment;
        return this;
    }

    public GitHubWebhookCodeScanningAlertClosedByUserAlertBuilder dismissedReason(final GitHubWebhookCodeScanningAlertAppearedInBranchAlertDismissedReason dismissedReason) {
        this.dismissedReason = dismissedReason;
        return this;
    }

    public GitHubWebhookCodeScanningAlertClosedByUserAlertBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookCodeScanningAlertClosedByUserAlertBuilder mostRecentInstance(final GitHubWebhookAlertInstance mostRecentInstance) {
        this.mostRecentInstance = mostRecentInstance;
        return this;
    }

    public GitHubWebhookCodeScanningAlertClosedByUserAlertBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubWebhookCodeScanningAlertClosedByUserAlertBuilder rule(final GitHubWebhookCodeScanningAlertFixedAlertRule rule) {
        this.rule = rule;
        return this;
    }

    public GitHubWebhookCodeScanningAlertClosedByUserAlertBuilder state(final GitHubWebhookCodeScanningAlertClosedByUserAlertState state) {
        this.state = state;
        return this;
    }

    public GitHubWebhookCodeScanningAlertClosedByUserAlertBuilder tool(final GitHubWebhookCodeScanningAlertFixedAlertTool tool) {
        this.tool = tool;
        return this;
    }

    public GitHubWebhookCodeScanningAlertClosedByUserAlertBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookCodeScanningAlertClosedByUserAlertBuilder dismissalApprovedBy(final GitHubWebhookUser dismissalApprovedBy) {
        this.dismissalApprovedBy = dismissalApprovedBy;
        return this;
    }

    public GitHubWebhookCodeScanningAlertClosedByUserAlert build() {
        return new GitHubWebhookCodeScanningAlertClosedByUserAlert(assignees, createdAt, dismissedAt, dismissedBy, dismissedComment, dismissedReason, htmlUrl, mostRecentInstance, number, rule, state, tool, url, dismissalApprovedBy);
    }
}
