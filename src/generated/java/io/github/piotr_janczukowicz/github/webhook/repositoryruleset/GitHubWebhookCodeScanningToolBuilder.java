package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookCodeScanningToolBuilder {

    private GitHubWebhookCodeScanningToolAlertsThreshold alertsThreshold;
    private GitHubWebhookCodeScanningToolSecurityAlertsThreshold securityAlertsThreshold;
    private String tool;

    private GitHubWebhookCodeScanningToolBuilder() {}

    public static GitHubWebhookCodeScanningToolBuilder builder() {
        return new GitHubWebhookCodeScanningToolBuilder();
    }

    public static GitHubWebhookCodeScanningToolBuilder builder(final GitHubWebhookCodeScanningTool from) {
        return new GitHubWebhookCodeScanningToolBuilder()
                .alertsThreshold(from.alertsThreshold())
                .securityAlertsThreshold(from.securityAlertsThreshold())
                .tool(from.tool());
    }

    public GitHubWebhookCodeScanningToolBuilder alertsThreshold(final GitHubWebhookCodeScanningToolAlertsThreshold alertsThreshold) {
        this.alertsThreshold = alertsThreshold;
        return this;
    }

    public GitHubWebhookCodeScanningToolBuilder securityAlertsThreshold(final GitHubWebhookCodeScanningToolSecurityAlertsThreshold securityAlertsThreshold) {
        this.securityAlertsThreshold = securityAlertsThreshold;
        return this;
    }

    public GitHubWebhookCodeScanningToolBuilder tool(final String tool) {
        this.tool = tool;
        return this;
    }

    public GitHubWebhookCodeScanningTool build() {
        return new GitHubWebhookCodeScanningTool(alertsThreshold, securityAlertsThreshold, tool);
    }
}
