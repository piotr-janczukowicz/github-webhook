package io.github.piotr_janczukowicz.github.webhook.secretscanningcustompattern;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookSecretScanningCustomPatternBulkDryRunCompletedEventBuilder {

    private GitHubWebhookSecretScanningCustomPatternBulkDryRunStatus dryRun;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookSecretScanningCustomPatternBulkDryRunCompletedEventBuilder() {}

    public static GitHubWebhookSecretScanningCustomPatternBulkDryRunCompletedEventBuilder builder() {
        return new GitHubWebhookSecretScanningCustomPatternBulkDryRunCompletedEventBuilder();
    }

    public static GitHubWebhookSecretScanningCustomPatternBulkDryRunCompletedEventBuilder builder(final GitHubWebhookSecretScanningCustomPatternBulkDryRunCompletedEvent from) {
        return new GitHubWebhookSecretScanningCustomPatternBulkDryRunCompletedEventBuilder()
                .dryRun(from.dryRun())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookSecretScanningCustomPatternBulkDryRunCompletedEventBuilder dryRun(final GitHubWebhookSecretScanningCustomPatternBulkDryRunStatus dryRun) {
        this.dryRun = dryRun;
        return this;
    }

    public GitHubWebhookSecretScanningCustomPatternBulkDryRunCompletedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookSecretScanningCustomPatternBulkDryRunCompletedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookSecretScanningCustomPatternBulkDryRunCompletedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookSecretScanningCustomPatternBulkDryRunCompletedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookSecretScanningCustomPatternBulkDryRunCompletedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookSecretScanningCustomPatternBulkDryRunCompletedEvent build() {
        return new GitHubWebhookSecretScanningCustomPatternBulkDryRunCompletedEvent(dryRun, enterprise, installation, organization, repository, sender);
    }
}
