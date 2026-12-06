package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookDependabotAlertFixedAlertDependencyPackageBuilder {

    private String ecosystem;
    private String name;

    private GitHubWebhookDependabotAlertFixedAlertDependencyPackageBuilder() {}

    public static GitHubWebhookDependabotAlertFixedAlertDependencyPackageBuilder builder() {
        return new GitHubWebhookDependabotAlertFixedAlertDependencyPackageBuilder();
    }

    public static GitHubWebhookDependabotAlertFixedAlertDependencyPackageBuilder builder(final GitHubWebhookDependabotAlertFixedAlertDependencyPackage from) {
        return new GitHubWebhookDependabotAlertFixedAlertDependencyPackageBuilder()
                .ecosystem(from.ecosystem())
                .name(from.name());
    }

    public GitHubWebhookDependabotAlertFixedAlertDependencyPackageBuilder ecosystem(final String ecosystem) {
        this.ecosystem = ecosystem;
        return this;
    }

    public GitHubWebhookDependabotAlertFixedAlertDependencyPackageBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookDependabotAlertFixedAlertDependencyPackage build() {
        return new GitHubWebhookDependabotAlertFixedAlertDependencyPackage(ecosystem, name);
    }
}
