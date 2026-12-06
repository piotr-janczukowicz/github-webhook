package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubWebhookCodeScanningTool(
        GitHubWebhookCodeScanningToolAlertsThreshold alertsThreshold,
        GitHubWebhookCodeScanningToolSecurityAlertsThreshold securityAlertsThreshold,
        String tool) {
    public GitHubWebhookCodeScanningTool {
        requireNonNull(alertsThreshold, "alertsThreshold");
        requireNonNull(securityAlertsThreshold, "securityAlertsThreshold");
        requireNonNull(tool, "tool");
    }
}
