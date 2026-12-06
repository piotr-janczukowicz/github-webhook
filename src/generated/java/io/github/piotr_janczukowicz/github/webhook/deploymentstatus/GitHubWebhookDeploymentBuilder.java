package io.github.piotr_janczukowicz.github.webhook.deploymentstatus;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.time.Instant;

@Generated
public final class GitHubWebhookDeploymentBuilder {

    private Instant createdAt;
    private GitHubWebhookUser creator;
    private String description;
    private String environment;
    private long id;
    private String nodeId;
    private String originalEnvironment;
    private GitHubWebhookDeploymentPayload payload;
    private GitHubWebhookApp performedViaGithubApp;
    private Boolean productionEnvironment;
    private String ref;
    private String repositoryUrl;
    private String sha;
    private String statusesUrl;
    private String task;
    private Boolean transientEnvironment;
    private Instant updatedAt;
    private String url;

    private GitHubWebhookDeploymentBuilder() {}

    public static GitHubWebhookDeploymentBuilder builder() {
        return new GitHubWebhookDeploymentBuilder();
    }

    public static GitHubWebhookDeploymentBuilder builder(final GitHubWebhookDeployment from) {
        return new GitHubWebhookDeploymentBuilder()
                .createdAt(from.createdAt())
                .creator(from.creator())
                .description(from.description())
                .environment(from.environment())
                .id(from.id())
                .nodeId(from.nodeId())
                .originalEnvironment(from.originalEnvironment())
                .payload(from.payload())
                .performedViaGithubApp(from.performedViaGithubApp())
                .productionEnvironment(from.productionEnvironment())
                .ref(from.ref())
                .repositoryUrl(from.repositoryUrl())
                .sha(from.sha())
                .statusesUrl(from.statusesUrl())
                .task(from.task())
                .transientEnvironment(from.transientEnvironment())
                .updatedAt(from.updatedAt())
                .url(from.url());
    }

    public GitHubWebhookDeploymentBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookDeploymentBuilder creator(final GitHubWebhookUser creator) {
        this.creator = creator;
        return this;
    }

    public GitHubWebhookDeploymentBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookDeploymentBuilder environment(final String environment) {
        this.environment = environment;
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

    public GitHubWebhookDeploymentBuilder originalEnvironment(final String originalEnvironment) {
        this.originalEnvironment = originalEnvironment;
        return this;
    }

    public GitHubWebhookDeploymentBuilder payload(final GitHubWebhookDeploymentPayload payload) {
        this.payload = payload;
        return this;
    }

    public GitHubWebhookDeploymentBuilder performedViaGithubApp(final GitHubWebhookApp performedViaGithubApp) {
        this.performedViaGithubApp = performedViaGithubApp;
        return this;
    }

    public GitHubWebhookDeploymentBuilder productionEnvironment(final Boolean productionEnvironment) {
        this.productionEnvironment = productionEnvironment;
        return this;
    }

    public GitHubWebhookDeploymentBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubWebhookDeploymentBuilder repositoryUrl(final String repositoryUrl) {
        this.repositoryUrl = repositoryUrl;
        return this;
    }

    public GitHubWebhookDeploymentBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubWebhookDeploymentBuilder statusesUrl(final String statusesUrl) {
        this.statusesUrl = statusesUrl;
        return this;
    }

    public GitHubWebhookDeploymentBuilder task(final String task) {
        this.task = task;
        return this;
    }

    public GitHubWebhookDeploymentBuilder transientEnvironment(final Boolean transientEnvironment) {
        this.transientEnvironment = transientEnvironment;
        return this;
    }

    public GitHubWebhookDeploymentBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWebhookDeploymentBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookDeployment build() {
        return new GitHubWebhookDeployment(createdAt, creator, description, environment, id, nodeId, originalEnvironment, payload, performedViaGithubApp, productionEnvironment, ref, repositoryUrl, sha, statusesUrl, task, transientEnvironment, updatedAt, url);
    }
}
