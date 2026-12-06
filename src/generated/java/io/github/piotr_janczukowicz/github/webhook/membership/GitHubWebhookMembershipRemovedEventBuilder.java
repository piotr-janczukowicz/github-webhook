package io.github.piotr_janczukowicz.github.webhook.membership;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;

@Generated
public final class GitHubWebhookMembershipRemovedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookUser member;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookMembershipRemovedScope scope;
    private GitHubWebhookUser sender;
    private GitHubWebhookTeam team;

    private GitHubWebhookMembershipRemovedEventBuilder() {}

    public static GitHubWebhookMembershipRemovedEventBuilder builder() {
        return new GitHubWebhookMembershipRemovedEventBuilder();
    }

    public static GitHubWebhookMembershipRemovedEventBuilder builder(final GitHubWebhookMembershipRemovedEvent from) {
        return new GitHubWebhookMembershipRemovedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .member(from.member())
                .organization(from.organization())
                .repository(from.repository())
                .scope(from.scope())
                .sender(from.sender())
                .team(from.team());
    }

    public GitHubWebhookMembershipRemovedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookMembershipRemovedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookMembershipRemovedEventBuilder member(final GitHubWebhookUser member) {
        this.member = member;
        return this;
    }

    public GitHubWebhookMembershipRemovedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookMembershipRemovedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookMembershipRemovedEventBuilder scope(final GitHubWebhookMembershipRemovedScope scope) {
        this.scope = scope;
        return this;
    }

    public GitHubWebhookMembershipRemovedEventBuilder sender(final GitHubWebhookUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookMembershipRemovedEventBuilder team(final GitHubWebhookTeam team) {
        this.team = team;
        return this;
    }

    public GitHubWebhookMembershipRemovedEvent build() {
        return new GitHubWebhookMembershipRemovedEvent(enterprise, installation, member, organization, repository, scope, sender, team);
    }
}
