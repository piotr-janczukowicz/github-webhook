package io.github.piotr_janczukowicz.github.webhook.dependabotalert;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDependabotAlertFixedAlertDependencyPackage;

@Generated
public final class GitHubWebhookDependabotAlertFixedAlertDependencyBuilder {

    private GitHubWebhookDependabotAlertFixedAlertDependencyPackage packageValue;
    private String manifestPath;
    private String versionRequirement;
    private GitHubWebhookDependabotAlertFixedAlertDependencyScope scope;
    private GitHubWebhookDependabotAlertFixedAlertDependencyRelationship relationship;

    private GitHubWebhookDependabotAlertFixedAlertDependencyBuilder() {}

    public static GitHubWebhookDependabotAlertFixedAlertDependencyBuilder builder() {
        return new GitHubWebhookDependabotAlertFixedAlertDependencyBuilder();
    }

    public static GitHubWebhookDependabotAlertFixedAlertDependencyBuilder builder(final GitHubWebhookDependabotAlertFixedAlertDependency from) {
        return new GitHubWebhookDependabotAlertFixedAlertDependencyBuilder()
                .packageValue(from.packageValue())
                .manifestPath(from.manifestPath())
                .versionRequirement(from.versionRequirement())
                .scope(from.scope())
                .relationship(from.relationship());
    }

    public GitHubWebhookDependabotAlertFixedAlertDependencyBuilder packageValue(final GitHubWebhookDependabotAlertFixedAlertDependencyPackage packageValue) {
        this.packageValue = packageValue;
        return this;
    }

    public GitHubWebhookDependabotAlertFixedAlertDependencyBuilder manifestPath(final String manifestPath) {
        this.manifestPath = manifestPath;
        return this;
    }

    public GitHubWebhookDependabotAlertFixedAlertDependencyBuilder versionRequirement(final String versionRequirement) {
        this.versionRequirement = versionRequirement;
        return this;
    }

    public GitHubWebhookDependabotAlertFixedAlertDependencyBuilder scope(final GitHubWebhookDependabotAlertFixedAlertDependencyScope scope) {
        this.scope = scope;
        return this;
    }

    public GitHubWebhookDependabotAlertFixedAlertDependencyBuilder relationship(final GitHubWebhookDependabotAlertFixedAlertDependencyRelationship relationship) {
        this.relationship = relationship;
        return this;
    }

    public GitHubWebhookDependabotAlertFixedAlertDependency build() {
        return new GitHubWebhookDependabotAlertFixedAlertDependency(packageValue, manifestPath, versionRequirement, scope, relationship);
    }
}
