package io.github.piotr_janczukowicz.github.webhook.codescanningalert;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookCodeScanningAlertReopenedByUserAlertRuleBuilder {

    private String description;
    private String id;
    private GitHubWebhookCodeScanningAlertFixedAlertRuleSeverity severity;

    private GitHubWebhookCodeScanningAlertReopenedByUserAlertRuleBuilder() {}

    public static GitHubWebhookCodeScanningAlertReopenedByUserAlertRuleBuilder builder() {
        return new GitHubWebhookCodeScanningAlertReopenedByUserAlertRuleBuilder();
    }

    public static GitHubWebhookCodeScanningAlertReopenedByUserAlertRuleBuilder builder(final GitHubWebhookCodeScanningAlertReopenedByUserAlertRule from) {
        return new GitHubWebhookCodeScanningAlertReopenedByUserAlertRuleBuilder()
                .description(from.description())
                .id(from.id())
                .severity(from.severity());
    }

    public GitHubWebhookCodeScanningAlertReopenedByUserAlertRuleBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookCodeScanningAlertReopenedByUserAlertRuleBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookCodeScanningAlertReopenedByUserAlertRuleBuilder severity(final GitHubWebhookCodeScanningAlertFixedAlertRuleSeverity severity) {
        this.severity = severity;
        return this;
    }

    public GitHubWebhookCodeScanningAlertReopenedByUserAlertRule build() {
        return new GitHubWebhookCodeScanningAlertReopenedByUserAlertRule(description, id, severity);
    }
}
