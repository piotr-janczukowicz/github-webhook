package io.github.piotr_janczukowicz.github.webhook.organization;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;

@Generated
public final class GitHubWebhookOrganizationMemberInvitedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationMemberInvitedInvitation invitation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;
    private GitHubWebhookUser user;

    private GitHubWebhookOrganizationMemberInvitedEventBuilder() {}

    public static GitHubWebhookOrganizationMemberInvitedEventBuilder builder() {
        return new GitHubWebhookOrganizationMemberInvitedEventBuilder();
    }

    public static GitHubWebhookOrganizationMemberInvitedEventBuilder builder(final GitHubWebhookOrganizationMemberInvitedEvent from) {
        return new GitHubWebhookOrganizationMemberInvitedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .invitation(from.invitation())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender())
                .user(from.user());
    }

    public GitHubWebhookOrganizationMemberInvitedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookOrganizationMemberInvitedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookOrganizationMemberInvitedEventBuilder invitation(final GitHubWebhookOrganizationMemberInvitedInvitation invitation) {
        this.invitation = invitation;
        return this;
    }

    public GitHubWebhookOrganizationMemberInvitedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookOrganizationMemberInvitedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookOrganizationMemberInvitedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookOrganizationMemberInvitedEventBuilder user(final GitHubWebhookUser user) {
        this.user = user;
        return this;
    }

    public GitHubWebhookOrganizationMemberInvitedEvent build() {
        return new GitHubWebhookOrganizationMemberInvitedEvent(enterprise, installation, invitation, organization, repository, sender, user);
    }
}
