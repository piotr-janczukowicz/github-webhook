package io.github.piotr_janczukowicz.github.webhook.dependabotalert;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookDependabotAlertFixedAlertReachabilityBuilder {

    private GitHubWebhookDependabotAlertFixedAlertReachabilityVerdict verdict;
    private GitHubWebhookDependabotAlertFixedAlertReachabilityReason reason;

    private GitHubWebhookDependabotAlertFixedAlertReachabilityBuilder() {}

    public static GitHubWebhookDependabotAlertFixedAlertReachabilityBuilder builder() {
        return new GitHubWebhookDependabotAlertFixedAlertReachabilityBuilder();
    }

    public static GitHubWebhookDependabotAlertFixedAlertReachabilityBuilder builder(final GitHubWebhookDependabotAlertFixedAlertReachability from) {
        return new GitHubWebhookDependabotAlertFixedAlertReachabilityBuilder()
                .verdict(from.verdict())
                .reason(from.reason());
    }

    public GitHubWebhookDependabotAlertFixedAlertReachabilityBuilder verdict(final GitHubWebhookDependabotAlertFixedAlertReachabilityVerdict verdict) {
        this.verdict = verdict;
        return this;
    }

    public GitHubWebhookDependabotAlertFixedAlertReachabilityBuilder reason(final GitHubWebhookDependabotAlertFixedAlertReachabilityReason reason) {
        this.reason = reason;
        return this;
    }

    public GitHubWebhookDependabotAlertFixedAlertReachability build() {
        return new GitHubWebhookDependabotAlertFixedAlertReachability(verdict, reason);
    }
}
