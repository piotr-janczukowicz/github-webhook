package io.github.piotr_janczukowicz.github.webhook.dependabotalert;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDependabotAlertFixedAlertDependencyPackage;

@Generated
public final class GitHubWebhookDependabotAlertWithdrawnAlertDependencyBuilder {

    private GitHubWebhookDependabotAlertFixedAlertDependencyPackage packageValue;
    private String manifestPath;
    private String versionRequirement;
    private GitHubWebhookDependabotAlertFixedAlertDependencyScope scope;
    private GitHubWebhookDependabotAlertFixedAlertDependencyRelationship relationship;

    private GitHubWebhookDependabotAlertWithdrawnAlertDependencyBuilder() {}

    public static GitHubWebhookDependabotAlertWithdrawnAlertDependencyBuilder builder() {
        return new GitHubWebhookDependabotAlertWithdrawnAlertDependencyBuilder();
    }

    public static GitHubWebhookDependabotAlertWithdrawnAlertDependencyBuilder builder(final GitHubWebhookDependabotAlertWithdrawnAlertDependency from) {
        return new GitHubWebhookDependabotAlertWithdrawnAlertDependencyBuilder()
                .packageValue(from.packageValue())
                .manifestPath(from.manifestPath())
                .versionRequirement(from.versionRequirement())
                .scope(from.scope())
                .relationship(from.relationship());
    }

    public GitHubWebhookDependabotAlertWithdrawnAlertDependencyBuilder packageValue(final GitHubWebhookDependabotAlertFixedAlertDependencyPackage packageValue) {
        this.packageValue = packageValue;
        return this;
    }

    public GitHubWebhookDependabotAlertWithdrawnAlertDependencyBuilder manifestPath(final String manifestPath) {
        this.manifestPath = manifestPath;
        return this;
    }

    public GitHubWebhookDependabotAlertWithdrawnAlertDependencyBuilder versionRequirement(final String versionRequirement) {
        this.versionRequirement = versionRequirement;
        return this;
    }

    public GitHubWebhookDependabotAlertWithdrawnAlertDependencyBuilder scope(final GitHubWebhookDependabotAlertFixedAlertDependencyScope scope) {
        this.scope = scope;
        return this;
    }

    public GitHubWebhookDependabotAlertWithdrawnAlertDependencyBuilder relationship(final GitHubWebhookDependabotAlertFixedAlertDependencyRelationship relationship) {
        this.relationship = relationship;
        return this;
    }

    public GitHubWebhookDependabotAlertWithdrawnAlertDependency build() {
        return new GitHubWebhookDependabotAlertWithdrawnAlertDependency(packageValue, manifestPath, versionRequirement, scope, relationship);
    }
}
