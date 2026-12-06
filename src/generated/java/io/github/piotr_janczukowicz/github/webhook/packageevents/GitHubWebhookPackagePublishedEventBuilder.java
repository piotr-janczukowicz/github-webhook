package io.github.piotr_janczukowicz.github.webhook.packageevents;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookPackagePublishedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookPackagePublishedPackage packageValue;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookPackagePublishedEventBuilder() {}

    public static GitHubWebhookPackagePublishedEventBuilder builder() {
        return new GitHubWebhookPackagePublishedEventBuilder();
    }

    public static GitHubWebhookPackagePublishedEventBuilder builder(final GitHubWebhookPackagePublishedEvent from) {
        return new GitHubWebhookPackagePublishedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .packageValue(from.packageValue())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookPackagePublishedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookPackagePublishedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookPackagePublishedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookPackagePublishedEventBuilder packageValue(final GitHubWebhookPackagePublishedPackage packageValue) {
        this.packageValue = packageValue;
        return this;
    }

    public GitHubWebhookPackagePublishedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookPackagePublishedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookPackagePublishedEvent build() {
        return new GitHubWebhookPackagePublishedEvent(enterprise, installation, organization, packageValue, repository, sender);
    }
}
