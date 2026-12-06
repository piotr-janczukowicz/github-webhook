package io.github.piotr_janczukowicz.github.webhook.orgblock;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;

@Generated
public final class GitHubWebhookOrgBlockBlockedEventBuilder {

    private GitHubWebhookUser blockedUser;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookOrgBlockBlockedEventBuilder() {}

    public static GitHubWebhookOrgBlockBlockedEventBuilder builder() {
        return new GitHubWebhookOrgBlockBlockedEventBuilder();
    }

    public static GitHubWebhookOrgBlockBlockedEventBuilder builder(final GitHubWebhookOrgBlockBlockedEvent from) {
        return new GitHubWebhookOrgBlockBlockedEventBuilder()
                .blockedUser(from.blockedUser())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookOrgBlockBlockedEventBuilder blockedUser(final GitHubWebhookUser blockedUser) {
        this.blockedUser = blockedUser;
        return this;
    }

    public GitHubWebhookOrgBlockBlockedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookOrgBlockBlockedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookOrgBlockBlockedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookOrgBlockBlockedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookOrgBlockBlockedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookOrgBlockBlockedEvent build() {
        return new GitHubWebhookOrgBlockBlockedEvent(blockedUser, enterprise, installation, organization, repository, sender);
    }
}
