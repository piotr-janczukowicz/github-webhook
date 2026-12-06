package io.github.piotr_janczukowicz.github.webhook.securityadvisory;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookSecurityAdvisoryPublishedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisory securityAdvisory;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookSecurityAdvisoryPublishedEventBuilder() {}

    public static GitHubWebhookSecurityAdvisoryPublishedEventBuilder builder() {
        return new GitHubWebhookSecurityAdvisoryPublishedEventBuilder();
    }

    public static GitHubWebhookSecurityAdvisoryPublishedEventBuilder builder(final GitHubWebhookSecurityAdvisoryPublishedEvent from) {
        return new GitHubWebhookSecurityAdvisoryPublishedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .securityAdvisory(from.securityAdvisory())
                .sender(from.sender());
    }

    public GitHubWebhookSecurityAdvisoryPublishedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookSecurityAdvisoryPublishedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookSecurityAdvisoryPublishedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookSecurityAdvisoryPublishedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookSecurityAdvisoryPublishedEventBuilder securityAdvisory(final GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisory securityAdvisory) {
        this.securityAdvisory = securityAdvisory;
        return this;
    }

    public GitHubWebhookSecurityAdvisoryPublishedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookSecurityAdvisoryPublishedEvent build() {
        return new GitHubWebhookSecurityAdvisoryPublishedEvent(enterprise, installation, organization, repository, securityAdvisory, sender);
    }
}
