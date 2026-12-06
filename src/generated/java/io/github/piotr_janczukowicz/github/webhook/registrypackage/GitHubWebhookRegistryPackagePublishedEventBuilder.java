package io.github.piotr_janczukowicz.github.webhook.registrypackage;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookRegistryPackagePublishedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookRegistryPackagePublishedRegistryPackage registryPackage;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookRegistryPackagePublishedEventBuilder() {}

    public static GitHubWebhookRegistryPackagePublishedEventBuilder builder() {
        return new GitHubWebhookRegistryPackagePublishedEventBuilder();
    }

    public static GitHubWebhookRegistryPackagePublishedEventBuilder builder(final GitHubWebhookRegistryPackagePublishedEvent from) {
        return new GitHubWebhookRegistryPackagePublishedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .registryPackage(from.registryPackage())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookRegistryPackagePublishedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedEventBuilder registryPackage(final GitHubWebhookRegistryPackagePublishedRegistryPackage registryPackage) {
        this.registryPackage = registryPackage;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookRegistryPackagePublishedEvent build() {
        return new GitHubWebhookRegistryPackagePublishedEvent(enterprise, installation, organization, registryPackage, repository, sender);
    }
}
