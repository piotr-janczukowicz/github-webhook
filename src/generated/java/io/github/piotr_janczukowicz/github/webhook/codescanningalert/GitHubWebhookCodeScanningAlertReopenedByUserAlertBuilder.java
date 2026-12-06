package io.github.piotr_janczukowicz.github.webhook.codescanningalert;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubWebhookCodeScanningAlertReopenedByUserAlertBuilder {

    private List<GitHubWebhookSimpleUser> assignees;
    private Instant createdAt;
    private String dismissedComment;
    private String htmlUrl;
    private GitHubWebhookAlertInstance mostRecentInstance;
    private int number;
    private GitHubWebhookCodeScanningAlertReopenedByUserAlertRule rule;
    private GitHubWebhookCodeScanningAlertReopenedByUserAlertState state;
    private GitHubWebhookCodeScanningAlertReopenedByUserAlertTool tool;
    private String url;

    private GitHubWebhookCodeScanningAlertReopenedByUserAlertBuilder() {}

    public static GitHubWebhookCodeScanningAlertReopenedByUserAlertBuilder builder() {
        return new GitHubWebhookCodeScanningAlertReopenedByUserAlertBuilder();
    }

    public static GitHubWebhookCodeScanningAlertReopenedByUserAlertBuilder builder(final GitHubWebhookCodeScanningAlertReopenedByUserAlert from) {
        return new GitHubWebhookCodeScanningAlertReopenedByUserAlertBuilder()
                .assignees(from.assignees())
                .createdAt(from.createdAt())
                .dismissedComment(from.dismissedComment())
                .htmlUrl(from.htmlUrl())
                .mostRecentInstance(from.mostRecentInstance())
                .number(from.number())
                .rule(from.rule())
                .state(from.state())
                .tool(from.tool())
                .url(from.url());
    }

    public GitHubWebhookCodeScanningAlertReopenedByUserAlertBuilder assignees(final List<GitHubWebhookSimpleUser> assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitHubWebhookCodeScanningAlertReopenedByUserAlertBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookCodeScanningAlertReopenedByUserAlertBuilder dismissedComment(final String dismissedComment) {
        this.dismissedComment = dismissedComment;
        return this;
    }

    public GitHubWebhookCodeScanningAlertReopenedByUserAlertBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookCodeScanningAlertReopenedByUserAlertBuilder mostRecentInstance(final GitHubWebhookAlertInstance mostRecentInstance) {
        this.mostRecentInstance = mostRecentInstance;
        return this;
    }

    public GitHubWebhookCodeScanningAlertReopenedByUserAlertBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubWebhookCodeScanningAlertReopenedByUserAlertBuilder rule(final GitHubWebhookCodeScanningAlertReopenedByUserAlertRule rule) {
        this.rule = rule;
        return this;
    }

    public GitHubWebhookCodeScanningAlertReopenedByUserAlertBuilder state(final GitHubWebhookCodeScanningAlertReopenedByUserAlertState state) {
        this.state = state;
        return this;
    }

    public GitHubWebhookCodeScanningAlertReopenedByUserAlertBuilder tool(final GitHubWebhookCodeScanningAlertReopenedByUserAlertTool tool) {
        this.tool = tool;
        return this;
    }

    public GitHubWebhookCodeScanningAlertReopenedByUserAlertBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookCodeScanningAlertReopenedByUserAlert build() {
        return new GitHubWebhookCodeScanningAlertReopenedByUserAlert(assignees, createdAt, dismissedComment, htmlUrl, mostRecentInstance, number, rule, state, tool, url);
    }
}
