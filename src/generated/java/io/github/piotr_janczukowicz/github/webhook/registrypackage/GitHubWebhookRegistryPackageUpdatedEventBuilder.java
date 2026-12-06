package io.github.piotr_janczukowicz.github.webhook.registrypackage;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookRegistryPackageUpdatedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookRegistryPackageUpdatedRegistryPackage registryPackage;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookRegistryPackageUpdatedEventBuilder() {}

    public static GitHubWebhookRegistryPackageUpdatedEventBuilder builder() {
        return new GitHubWebhookRegistryPackageUpdatedEventBuilder();
    }

    public static GitHubWebhookRegistryPackageUpdatedEventBuilder builder(final GitHubWebhookRegistryPackageUpdatedEvent from) {
        return new GitHubWebhookRegistryPackageUpdatedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .registryPackage(from.registryPackage())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookRegistryPackageUpdatedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedEventBuilder registryPackage(final GitHubWebhookRegistryPackageUpdatedRegistryPackage registryPackage) {
        this.registryPackage = registryPackage;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookRegistryPackageUpdatedEvent build() {
        return new GitHubWebhookRegistryPackageUpdatedEvent(enterprise, installation, organization, registryPackage, repository, sender);
    }
}
