package io.github.piotr_janczukowicz.github.webhook.codescanningalert;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubWebhookCodeScanningAlertAppearedInBranchAlertBuilder {

    private List<GitHubWebhookSimpleUser> assignees;
    private Instant createdAt;
    private Instant dismissedAt;
    private GitHubWebhookUser dismissedBy;
    private String dismissedComment;
    private GitHubWebhookCodeScanningAlertAppearedInBranchAlertDismissedReason dismissedReason;
    private String htmlUrl;
    private GitHubWebhookAlertInstance mostRecentInstance;
    private int number;
    private GitHubWebhookCodeScanningAlertReopenedByUserAlertRule rule;
    private GitHubWebhookAlertInstanceState state;
    private GitHubWebhookCodeScanningAlertReopenedByUserAlertTool tool;
    private String url;

    private GitHubWebhookCodeScanningAlertAppearedInBranchAlertBuilder() {}

    public static GitHubWebhookCodeScanningAlertAppearedInBranchAlertBuilder builder() {
        return new GitHubWebhookCodeScanningAlertAppearedInBranchAlertBuilder();
    }

    public static GitHubWebhookCodeScanningAlertAppearedInBranchAlertBuilder builder(final GitHubWebhookCodeScanningAlertAppearedInBranchAlert from) {
        return new GitHubWebhookCodeScanningAlertAppearedInBranchAlertBuilder()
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
                .url(from.url());
    }

    public GitHubWebhookCodeScanningAlertAppearedInBranchAlertBuilder assignees(final List<GitHubWebhookSimpleUser> assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitHubWebhookCodeScanningAlertAppearedInBranchAlertBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookCodeScanningAlertAppearedInBranchAlertBuilder dismissedAt(final Instant dismissedAt) {
        this.dismissedAt = dismissedAt;
        return this;
    }

    public GitHubWebhookCodeScanningAlertAppearedInBranchAlertBuilder dismissedBy(final GitHubWebhookUser dismissedBy) {
        this.dismissedBy = dismissedBy;
        return this;
    }

    public GitHubWebhookCodeScanningAlertAppearedInBranchAlertBuilder dismissedComment(final String dismissedComment) {
        this.dismissedComment = dismissedComment;
        return this;
    }

    public GitHubWebhookCodeScanningAlertAppearedInBranchAlertBuilder dismissedReason(final GitHubWebhookCodeScanningAlertAppearedInBranchAlertDismissedReason dismissedReason) {
        this.dismissedReason = dismissedReason;
        return this;
    }

    public GitHubWebhookCodeScanningAlertAppearedInBranchAlertBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookCodeScanningAlertAppearedInBranchAlertBuilder mostRecentInstance(final GitHubWebhookAlertInstance mostRecentInstance) {
        this.mostRecentInstance = mostRecentInstance;
        return this;
    }

    public GitHubWebhookCodeScanningAlertAppearedInBranchAlertBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubWebhookCodeScanningAlertAppearedInBranchAlertBuilder rule(final GitHubWebhookCodeScanningAlertReopenedByUserAlertRule rule) {
        this.rule = rule;
        return this;
    }

    public GitHubWebhookCodeScanningAlertAppearedInBranchAlertBuilder state(final GitHubWebhookAlertInstanceState state) {
        this.state = state;
        return this;
    }

    public GitHubWebhookCodeScanningAlertAppearedInBranchAlertBuilder tool(final GitHubWebhookCodeScanningAlertReopenedByUserAlertTool tool) {
        this.tool = tool;
        return this;
    }

    public GitHubWebhookCodeScanningAlertAppearedInBranchAlertBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookCodeScanningAlertAppearedInBranchAlert build() {
        return new GitHubWebhookCodeScanningAlertAppearedInBranchAlert(assignees, createdAt, dismissedAt, dismissedBy, dismissedComment, dismissedReason, htmlUrl, mostRecentInstance, number, rule, state, tool, url);
    }
}
