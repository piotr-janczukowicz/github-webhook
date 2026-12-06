package io.github.piotr_janczukowicz.github.webhook.packageevents;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookPackageUpdatedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookPackageUpdatedPackage packageValue;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookPackageUpdatedEventBuilder() {}

    public static GitHubWebhookPackageUpdatedEventBuilder builder() {
        return new GitHubWebhookPackageUpdatedEventBuilder();
    }

    public static GitHubWebhookPackageUpdatedEventBuilder builder(final GitHubWebhookPackageUpdatedEvent from) {
        return new GitHubWebhookPackageUpdatedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .packageValue(from.packageValue())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookPackageUpdatedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookPackageUpdatedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookPackageUpdatedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookPackageUpdatedEventBuilder packageValue(final GitHubWebhookPackageUpdatedPackage packageValue) {
        this.packageValue = packageValue;
        return this;
    }

    public GitHubWebhookPackageUpdatedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookPackageUpdatedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookPackageUpdatedEvent build() {
        return new GitHubWebhookPackageUpdatedEvent(enterprise, installation, organization, packageValue, repository, sender);
    }
}
