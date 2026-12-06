package io.github.piotr_janczukowicz.github.webhook.organization;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookOrganizationMemberAddedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookMembership membership;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookOrganizationMemberAddedEventBuilder() {}

    public static GitHubWebhookOrganizationMemberAddedEventBuilder builder() {
        return new GitHubWebhookOrganizationMemberAddedEventBuilder();
    }

    public static GitHubWebhookOrganizationMemberAddedEventBuilder builder(final GitHubWebhookOrganizationMemberAddedEvent from) {
        return new GitHubWebhookOrganizationMemberAddedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .membership(from.membership())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookOrganizationMemberAddedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookOrganizationMemberAddedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookOrganizationMemberAddedEventBuilder membership(final GitHubWebhookMembership membership) {
        this.membership = membership;
        return this;
    }

    public GitHubWebhookOrganizationMemberAddedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookOrganizationMemberAddedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookOrganizationMemberAddedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookOrganizationMemberAddedEvent build() {
        return new GitHubWebhookOrganizationMemberAddedEvent(enterprise, installation, membership, organization, repository, sender);
    }
}
