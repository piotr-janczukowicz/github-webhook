package io.github.piotr_janczukowicz.github.webhook.dependabotalert;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubWebhookDependabotAlertWithdrawnAlertBuilder {

    private long id;
    private String nodeId;
    private int number;
    private GitHubWebhookDependabotAlertWithdrawnAlertState state;
    private GitHubWebhookDependabotAlertWithdrawnAlertDependency dependency;
    private GitHubWebhookDependabotAlertWithdrawnAlertSecurityAdvisory securityAdvisory;
    private String url;
    private String htmlUrl;
    private Instant createdAt;
    private Instant withdrawnAt;

    private GitHubWebhookDependabotAlertWithdrawnAlertBuilder() {}

    public static GitHubWebhookDependabotAlertWithdrawnAlertBuilder builder() {
        return new GitHubWebhookDependabotAlertWithdrawnAlertBuilder();
    }

    public static GitHubWebhookDependabotAlertWithdrawnAlertBuilder builder(final GitHubWebhookDependabotAlertWithdrawnAlert from) {
        return new GitHubWebhookDependabotAlertWithdrawnAlertBuilder()
                .id(from.id())
                .nodeId(from.nodeId())
                .number(from.number())
                .state(from.state())
                .dependency(from.dependency())
                .securityAdvisory(from.securityAdvisory())
                .url(from.url())
                .htmlUrl(from.htmlUrl())
                .createdAt(from.createdAt())
                .withdrawnAt(from.withdrawnAt());
    }

    public GitHubWebhookDependabotAlertWithdrawnAlertBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWebhookDependabotAlertWithdrawnAlertBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWebhookDependabotAlertWithdrawnAlertBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubWebhookDependabotAlertWithdrawnAlertBuilder state(final GitHubWebhookDependabotAlertWithdrawnAlertState state) {
        this.state = state;
        return this;
    }

    public GitHubWebhookDependabotAlertWithdrawnAlertBuilder dependency(final GitHubWebhookDependabotAlertWithdrawnAlertDependency dependency) {
        this.dependency = dependency;
        return this;
    }

    public GitHubWebhookDependabotAlertWithdrawnAlertBuilder securityAdvisory(final GitHubWebhookDependabotAlertWithdrawnAlertSecurityAdvisory securityAdvisory) {
        this.securityAdvisory = securityAdvisory;
        return this;
    }

    public GitHubWebhookDependabotAlertWithdrawnAlertBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookDependabotAlertWithdrawnAlertBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWebhookDependabotAlertWithdrawnAlertBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookDependabotAlertWithdrawnAlertBuilder withdrawnAt(final Instant withdrawnAt) {
        this.withdrawnAt = withdrawnAt;
        return this;
    }

    public GitHubWebhookDependabotAlertWithdrawnAlert build() {
        return new GitHubWebhookDependabotAlertWithdrawnAlert(id, nodeId, number, state, dependency, securityAdvisory, url, htmlUrl, createdAt, withdrawnAt);
    }
}
