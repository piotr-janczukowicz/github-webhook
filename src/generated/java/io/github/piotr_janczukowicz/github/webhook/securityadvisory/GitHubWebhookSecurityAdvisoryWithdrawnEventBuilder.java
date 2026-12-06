package io.github.piotr_janczukowicz.github.webhook.securityadvisory;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookSecurityAdvisoryWithdrawnEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSecurityAdvisoryWithdrawnSecurityAdvisory securityAdvisory;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookSecurityAdvisoryWithdrawnEventBuilder() {}

    public static GitHubWebhookSecurityAdvisoryWithdrawnEventBuilder builder() {
        return new GitHubWebhookSecurityAdvisoryWithdrawnEventBuilder();
    }

    public static GitHubWebhookSecurityAdvisoryWithdrawnEventBuilder builder(final GitHubWebhookSecurityAdvisoryWithdrawnEvent from) {
        return new GitHubWebhookSecurityAdvisoryWithdrawnEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .securityAdvisory(from.securityAdvisory())
                .sender(from.sender());
    }

    public GitHubWebhookSecurityAdvisoryWithdrawnEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookSecurityAdvisoryWithdrawnEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookSecurityAdvisoryWithdrawnEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookSecurityAdvisoryWithdrawnEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookSecurityAdvisoryWithdrawnEventBuilder securityAdvisory(final GitHubWebhookSecurityAdvisoryWithdrawnSecurityAdvisory securityAdvisory) {
        this.securityAdvisory = securityAdvisory;
        return this;
    }

    public GitHubWebhookSecurityAdvisoryWithdrawnEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookSecurityAdvisoryWithdrawnEvent build() {
        return new GitHubWebhookSecurityAdvisoryWithdrawnEvent(enterprise, installation, organization, repository, securityAdvisory, sender);
    }
}
