package io.github.piotr_janczukowicz.github.webhook.organization;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookOrganizationMemberRemovedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookMembership membership;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookOrganizationMemberRemovedEventBuilder() {}

    public static GitHubWebhookOrganizationMemberRemovedEventBuilder builder() {
        return new GitHubWebhookOrganizationMemberRemovedEventBuilder();
    }

    public static GitHubWebhookOrganizationMemberRemovedEventBuilder builder(final GitHubWebhookOrganizationMemberRemovedEvent from) {
        return new GitHubWebhookOrganizationMemberRemovedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .membership(from.membership())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookOrganizationMemberRemovedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookOrganizationMemberRemovedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookOrganizationMemberRemovedEventBuilder membership(final GitHubWebhookMembership membership) {
        this.membership = membership;
        return this;
    }

    public GitHubWebhookOrganizationMemberRemovedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookOrganizationMemberRemovedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookOrganizationMemberRemovedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookOrganizationMemberRemovedEvent build() {
        return new GitHubWebhookOrganizationMemberRemovedEvent(enterprise, installation, membership, organization, repository, sender);
    }
}
