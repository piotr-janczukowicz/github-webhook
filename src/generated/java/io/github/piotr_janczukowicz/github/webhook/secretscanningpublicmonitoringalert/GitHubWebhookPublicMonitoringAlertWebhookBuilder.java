package io.github.piotr_janczukowicz.github.webhook.secretscanningpublicmonitoringalert;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookPublicMonitoringAlertWebhookValidity;
import java.time.Instant;

@Generated
public final class GitHubWebhookPublicMonitoringAlertWebhookBuilder {

    private int number;
    private String url;
    private String secretType;
    private String secretTypeDisplayName;
    private Instant createdAt;
    private GitHubWebhookPublicMonitoringAlertWebhookValidity validity;
    private GitHubWebhookPublicMonitoringAlertWebhookRepository repository;
    private GitHubWebhookBaseGist gist;
    private GitHubWebhookPublicMonitoringAlertWebhookAttribution attribution;

    private GitHubWebhookPublicMonitoringAlertWebhookBuilder() {}

    public static GitHubWebhookPublicMonitoringAlertWebhookBuilder builder() {
        return new GitHubWebhookPublicMonitoringAlertWebhookBuilder();
    }

    public static GitHubWebhookPublicMonitoringAlertWebhookBuilder builder(final GitHubWebhookPublicMonitoringAlertWebhook from) {
        return new GitHubWebhookPublicMonitoringAlertWebhookBuilder()
                .number(from.number())
                .url(from.url())
                .secretType(from.secretType())
                .secretTypeDisplayName(from.secretTypeDisplayName())
                .createdAt(from.createdAt())
                .validity(from.validity())
                .repository(from.repository())
                .gist(from.gist())
                .attribution(from.attribution());
    }

    public GitHubWebhookPublicMonitoringAlertWebhookBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookBuilder secretType(final String secretType) {
        this.secretType = secretType;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookBuilder secretTypeDisplayName(final String secretTypeDisplayName) {
        this.secretTypeDisplayName = secretTypeDisplayName;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookBuilder validity(final GitHubWebhookPublicMonitoringAlertWebhookValidity validity) {
        this.validity = validity;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookBuilder repository(final GitHubWebhookPublicMonitoringAlertWebhookRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookBuilder gist(final GitHubWebhookBaseGist gist) {
        this.gist = gist;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhookBuilder attribution(final GitHubWebhookPublicMonitoringAlertWebhookAttribution attribution) {
        this.attribution = attribution;
        return this;
    }

    public GitHubWebhookPublicMonitoringAlertWebhook build() {
        return new GitHubWebhookPublicMonitoringAlertWebhook(number, url, secretType, secretTypeDisplayName, createdAt, validity, repository, gist, attribution);
    }
}
