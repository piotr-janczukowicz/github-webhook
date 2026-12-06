package io.github.piotr_janczukowicz.github.webhook.membership;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;

@Generated
public final class GitHubWebhookMembershipAddedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookUser member;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookMembershipAddedScope scope;
    private GitHubWebhookUser sender;
    private GitHubWebhookTeam team;

    private GitHubWebhookMembershipAddedEventBuilder() {}

    public static GitHubWebhookMembershipAddedEventBuilder builder() {
        return new GitHubWebhookMembershipAddedEventBuilder();
    }

    public static GitHubWebhookMembershipAddedEventBuilder builder(final GitHubWebhookMembershipAddedEvent from) {
        return new GitHubWebhookMembershipAddedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .member(from.member())
                .organization(from.organization())
                .repository(from.repository())
                .scope(from.scope())
                .sender(from.sender())
                .team(from.team());
    }

    public GitHubWebhookMembershipAddedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookMembershipAddedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookMembershipAddedEventBuilder member(final GitHubWebhookUser member) {
        this.member = member;
        return this;
    }

    public GitHubWebhookMembershipAddedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookMembershipAddedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookMembershipAddedEventBuilder scope(final GitHubWebhookMembershipAddedScope scope) {
        this.scope = scope;
        return this;
    }

    public GitHubWebhookMembershipAddedEventBuilder sender(final GitHubWebhookUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookMembershipAddedEventBuilder team(final GitHubWebhookTeam team) {
        this.team = team;
        return this;
    }

    public GitHubWebhookMembershipAddedEvent build() {
        return new GitHubWebhookMembershipAddedEvent(enterprise, installation, member, organization, repository, scope, sender, team);
    }
}
