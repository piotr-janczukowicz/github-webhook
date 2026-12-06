package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubWebhookDeploymentBuilder {

    private String url;
    private long id;
    private String nodeId;
    private String sha;
    private String ref;
    private String task;
    private GitHubWebhookDeploymentPayload payload;
    private String originalEnvironment;
    private String environment;
    private String description;
    private GitHubWebhookSimpleUser creator;
    private Instant createdAt;
    private Instant updatedAt;
    private String statusesUrl;
    private String repositoryUrl;
    private Boolean transientEnvironment;
    private Boolean productionEnvironment;
    private GitHubWebhookIntegration performedViaGithubApp;

    private GitHubWebhookDeploymentBuilder() {}

    public static GitHubWebhookDeploymentBuilder builder() {
        return new GitHubWebhookDeploymentBuilder();
    }

    public static GitHubWebhookDeploymentBuilder builder(final GitHubWebhookDeployment from) {
        return new GitHubWebhookDeploymentBuilder()
                .url(from.url())
                .id(from.id())
                .nodeId(from.nodeId())
                .sha(from.sha())
                .ref(from.ref())
                .task(from.task())
                .payload(from.payload())
                .originalEnvironment(from.originalEnvironment())
                .environment(from.environment())
                .description(from.description())
                .creator(from.creator())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .statusesUrl(from.statusesUrl())
                .repositoryUrl(from.repositoryUrl())
                .transientEnvironment(from.transientEnvironment())
                .productionEnvironment(from.productionEnvironment())
                .performedViaGithubApp(from.performedViaGithubApp());
    }

    public GitHubWebhookDeploymentBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookDeploymentBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookDeploymentBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookDeploymentBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubWebhookDeploymentBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubWebhookDeploymentBuilder task(final String task) {
        this.task = task;
        return this;
    }

    public GitHubWebhookDeploymentBuilder payload(final GitHubWebhookDeploymentPayload payload) {
        this.payload = payload;
        return this;
    }

    public GitHubWebhookDeploymentBuilder originalEnvironment(final String originalEnvironment) {
        this.originalEnvironment = originalEnvironment;
        return this;
    }

    public GitHubWebhookDeploymentBuilder environment(final String environment) {
        this.environment = environment;
        return this;
    }

    public GitHubWebhookDeploymentBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookDeploymentBuilder creator(final GitHubWebhookSimpleUser creator) {
        this.creator = creator;
        return this;
    }

    public GitHubWebhookDeploymentBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookDeploymentBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookDeploymentBuilder statusesUrl(final String statusesUrl) {
        this.statusesUrl = statusesUrl;
        return this;
    }

    public GitHubWebhookDeploymentBuilder repositoryUrl(final String repositoryUrl) {
        this.repositoryUrl = repositoryUrl;
        return this;
    }

    public GitHubWebhookDeploymentBuilder transientEnvironment(final Boolean transientEnvironment) {
        this.transientEnvironment = transientEnvironment;
        return this;
    }

    public GitHubWebhookDeploymentBuilder productionEnvironment(final Boolean productionEnvironment) {
        this.productionEnvironment = productionEnvironment;
        return this;
    }

    public GitHubWebhookDeploymentBuilder performedViaGithubApp(final GitHubWebhookIntegration performedViaGithubApp) {
        this.performedViaGithubApp = performedViaGithubApp;
        return this;
    }

    public GitHubWebhookDeployment build() {
        return new GitHubWebhookDeployment(url, id, nodeId, sha, ref, task, payload, originalEnvironment, environment, description, creator, createdAt, updatedAt, statusesUrl, repositoryUrl, transientEnvironment, productionEnvironment, performedViaGithubApp);
    }
}
