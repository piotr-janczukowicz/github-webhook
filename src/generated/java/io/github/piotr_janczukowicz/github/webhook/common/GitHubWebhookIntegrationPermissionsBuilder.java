package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitHubWebhookIntegrationPermissionsBuilder {

    private String issues;
    private String checks;
    private String metadata;
    private String contents;
    private String deployments;
    private Map<String, String> additionalProperties;

    private GitHubWebhookIntegrationPermissionsBuilder() {}

    public static GitHubWebhookIntegrationPermissionsBuilder builder() {
        return new GitHubWebhookIntegrationPermissionsBuilder();
    }

    public static GitHubWebhookIntegrationPermissionsBuilder builder(final GitHubWebhookIntegrationPermissions from) {
        return new GitHubWebhookIntegrationPermissionsBuilder()
                .issues(from.issues())
                .checks(from.checks())
                .metadata(from.metadata())
                .contents(from.contents())
                .deployments(from.deployments())
                .additionalProperties(from.additionalProperties());
    }

    public GitHubWebhookIntegrationPermissionsBuilder issues(final String issues) {
        this.issues = issues;
        return this;
    }

    public GitHubWebhookIntegrationPermissionsBuilder checks(final String checks) {
        this.checks = checks;
        return this;
    }

    public GitHubWebhookIntegrationPermissionsBuilder metadata(final String metadata) {
        this.metadata = metadata;
        return this;
    }

    public GitHubWebhookIntegrationPermissionsBuilder contents(final String contents) {
        this.contents = contents;
        return this;
    }

    public GitHubWebhookIntegrationPermissionsBuilder deployments(final String deployments) {
        this.deployments = deployments;
        return this;
    }

    public GitHubWebhookIntegrationPermissionsBuilder additionalProperties(final Map<String, String> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public GitHubWebhookIntegrationPermissions build() {
        return new GitHubWebhookIntegrationPermissions(issues, checks, metadata, contents, deployments, additionalProperties);
    }
}
