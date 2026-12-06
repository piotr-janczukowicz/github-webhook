package io.github.piotr_janczukowicz.github.webhook.securityadvisory;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookSecurityAdvisoryUpdatedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisory securityAdvisory;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookSecurityAdvisoryUpdatedEventBuilder() {}

    public static GitHubWebhookSecurityAdvisoryUpdatedEventBuilder builder() {
        return new GitHubWebhookSecurityAdvisoryUpdatedEventBuilder();
    }

    public static GitHubWebhookSecurityAdvisoryUpdatedEventBuilder builder(final GitHubWebhookSecurityAdvisoryUpdatedEvent from) {
        return new GitHubWebhookSecurityAdvisoryUpdatedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .securityAdvisory(from.securityAdvisory())
                .sender(from.sender());
    }

    public GitHubWebhookSecurityAdvisoryUpdatedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookSecurityAdvisoryUpdatedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookSecurityAdvisoryUpdatedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookSecurityAdvisoryUpdatedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookSecurityAdvisoryUpdatedEventBuilder securityAdvisory(final GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisory securityAdvisory) {
        this.securityAdvisory = securityAdvisory;
        return this;
    }

    public GitHubWebhookSecurityAdvisoryUpdatedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookSecurityAdvisoryUpdatedEvent build() {
        return new GitHubWebhookSecurityAdvisoryUpdatedEvent(enterprise, installation, organization, repository, securityAdvisory, sender);
    }
}
