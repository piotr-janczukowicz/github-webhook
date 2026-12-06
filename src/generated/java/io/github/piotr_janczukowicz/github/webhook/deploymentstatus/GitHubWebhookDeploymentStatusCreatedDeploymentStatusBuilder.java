package io.github.piotr_janczukowicz.github.webhook.deploymentstatus;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.time.Instant;

@Generated
public final class GitHubWebhookDeploymentStatusCreatedDeploymentStatusBuilder {

    private Instant createdAt;
    private GitHubWebhookUser creator;
    private String deploymentUrl;
    private String description;
    private String environment;
    private String environmentUrl;
    private long id;
    private String logUrl;
    private String nodeId;
    private GitHubWebhookDeploymentStatusCreatedDeploymentStatusPerformedViaGithubApp performedViaGithubApp;
    private String repositoryUrl;
    private String state;
    private String targetUrl;
    private Instant updatedAt;
    private String url;

    private GitHubWebhookDeploymentStatusCreatedDeploymentStatusBuilder() {}

    public static GitHubWebhookDeploymentStatusCreatedDeploymentStatusBuilder builder() {
        return new GitHubWebhookDeploymentStatusCreatedDeploymentStatusBuilder();
    }

    public static GitHubWebhookDeploymentStatusCreatedDeploymentStatusBuilder builder(final GitHubWebhookDeploymentStatusCreatedDeploymentStatus from) {
        return new GitHubWebhookDeploymentStatusCreatedDeploymentStatusBuilder()
                .createdAt(from.createdAt())
                .creator(from.creator())
                .deploymentUrl(from.deploymentUrl())
                .description(from.description())
                .environment(from.environment())
                .environmentUrl(from.environmentUrl())
                .id(from.id())
                .logUrl(from.logUrl())
                .nodeId(from.nodeId())
                .performedViaGithubApp(from.performedViaGithubApp())
                .repositoryUrl(from.repositoryUrl())
                .state(from.state())
                .targetUrl(from.targetUrl())
                .updatedAt(from.updatedAt())
                .url(from.url());
    }

    public GitHubWebhookDeploymentStatusCreatedDeploymentStatusBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookDeploymentStatusCreatedDeploymentStatusBuilder creator(final GitHubWebhookUser creator) {
        this.creator = creator;
        return this;
    }

    public GitHubWebhookDeploymentStatusCreatedDeploymentStatusBuilder deploymentUrl(final String deploymentUrl) {
        this.deploymentUrl = deploymentUrl;
        return this;
    }

    public GitHubWebhookDeploymentStatusCreatedDeploymentStatusBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookDeploymentStatusCreatedDeploymentStatusBuilder environment(final String environment) {
        this.environment = environment;
        return this;
    }

    public GitHubWebhookDeploymentStatusCreatedDeploymentStatusBuilder environmentUrl(final String environmentUrl) {
        this.environmentUrl = environmentUrl;
        return this;
    }

    public GitHubWebhookDeploymentStatusCreatedDeploymentStatusBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookDeploymentStatusCreatedDeploymentStatusBuilder logUrl(final String logUrl) {
        this.logUrl = logUrl;
        return this;
    }

    public GitHubWebhookDeploymentStatusCreatedDeploymentStatusBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookDeploymentStatusCreatedDeploymentStatusBuilder performedViaGithubApp(final GitHubWebhookDeploymentStatusCreatedDeploymentStatusPerformedViaGithubApp performedViaGithubApp) {
        this.performedViaGithubApp = performedViaGithubApp;
        return this;
    }

    public GitHubWebhookDeploymentStatusCreatedDeploymentStatusBuilder repositoryUrl(final String repositoryUrl) {
        this.repositoryUrl = repositoryUrl;
        return this;
    }

    public GitHubWebhookDeploymentStatusCreatedDeploymentStatusBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitHubWebhookDeploymentStatusCreatedDeploymentStatusBuilder targetUrl(final String targetUrl) {
        this.targetUrl = targetUrl;
        return this;
    }

    public GitHubWebhookDeploymentStatusCreatedDeploymentStatusBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookDeploymentStatusCreatedDeploymentStatusBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookDeploymentStatusCreatedDeploymentStatus build() {
        return new GitHubWebhookDeploymentStatusCreatedDeploymentStatus(createdAt, creator, deploymentUrl, description, environment, environmentUrl, id, logUrl, nodeId, performedViaGithubApp, repositoryUrl, state, targetUrl, updatedAt, url);
    }
}
