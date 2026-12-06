package io.github.piotr_janczukowicz.github.webhook.dependabotalert;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryEpssBuilder {

    private Double percentage;
    private Double percentile;

    private GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryEpssBuilder() {}

    public static GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryEpssBuilder builder() {
        return new GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryEpssBuilder();
    }

    public static GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryEpssBuilder builder(final GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryEpss from) {
        return new GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryEpssBuilder()
                .percentage(from.percentage())
                .percentile(from.percentile());
    }

    public GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryEpssBuilder percentage(final Double percentage) {
        this.percentage = percentage;
        return this;
    }

    public GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryEpssBuilder percentile(final Double percentile) {
        this.percentile = percentile;
        return this;
    }

    public GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryEpss build() {
        return new GitHubWebhookDependabotAlertFixedAlertSecurityAdvisoryEpss(percentage, percentile);
    }
}
