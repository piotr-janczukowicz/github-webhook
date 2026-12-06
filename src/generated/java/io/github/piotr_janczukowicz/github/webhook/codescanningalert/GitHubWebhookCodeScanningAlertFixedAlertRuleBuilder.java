package io.github.piotr_janczukowicz.github.webhook.codescanningalert;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubWebhookCodeScanningAlertFixedAlertRuleBuilder {

    private String description;
    private String fullDescription;
    private String help;
    private String helpUri;
    private String id;
    private String name;
    private GitHubWebhookCodeScanningAlertFixedAlertRuleSeverity severity;
    private List<String> tags;

    private GitHubWebhookCodeScanningAlertFixedAlertRuleBuilder() {}

    public static GitHubWebhookCodeScanningAlertFixedAlertRuleBuilder builder() {
        return new GitHubWebhookCodeScanningAlertFixedAlertRuleBuilder();
    }

    public static GitHubWebhookCodeScanningAlertFixedAlertRuleBuilder builder(final GitHubWebhookCodeScanningAlertFixedAlertRule from) {
        return new GitHubWebhookCodeScanningAlertFixedAlertRuleBuilder()
                .description(from.description())
                .fullDescription(from.fullDescription())
                .help(from.help())
                .helpUri(from.helpUri())
                .id(from.id())
                .name(from.name())
                .severity(from.severity())
                .tags(from.tags());
    }

    public GitHubWebhookCodeScanningAlertFixedAlertRuleBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookCodeScanningAlertFixedAlertRuleBuilder fullDescription(final String fullDescription) {
        this.fullDescription = fullDescription;
        return this;
    }

    public GitHubWebhookCodeScanningAlertFixedAlertRuleBuilder help(final String help) {
        this.help = help;
        return this;
    }

    public GitHubWebhookCodeScanningAlertFixedAlertRuleBuilder helpUri(final String helpUri) {
        this.helpUri = helpUri;
        return this;
    }

    public GitHubWebhookCodeScanningAlertFixedAlertRuleBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookCodeScanningAlertFixedAlertRuleBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookCodeScanningAlertFixedAlertRuleBuilder severity(final GitHubWebhookCodeScanningAlertFixedAlertRuleSeverity severity) {
        this.severity = severity;
        return this;
    }

    public GitHubWebhookCodeScanningAlertFixedAlertRuleBuilder tags(final List<String> tags) {
        this.tags = tags;
        return this;
    }

    public GitHubWebhookCodeScanningAlertFixedAlertRule build() {
        return new GitHubWebhookCodeScanningAlertFixedAlertRule(description, fullDescription, help, helpUri, id, name, severity, tags);
    }
}
