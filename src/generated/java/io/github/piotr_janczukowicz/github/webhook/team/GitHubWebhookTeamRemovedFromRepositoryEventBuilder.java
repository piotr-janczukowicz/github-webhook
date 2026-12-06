package io.github.piotr_janczukowicz.github.webhook.team;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookTeamRemovedFromRepositoryEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookRepository repository;
    private GitHubWebhookSimpleUser sender;
    private GitHubWebhookTeam team;

    private GitHubWebhookTeamRemovedFromRepositoryEventBuilder() {}

    public static GitHubWebhookTeamRemovedFromRepositoryEventBuilder builder() {
        return new GitHubWebhookTeamRemovedFromRepositoryEventBuilder();
    }

    public static GitHubWebhookTeamRemovedFromRepositoryEventBuilder builder(final GitHubWebhookTeamRemovedFromRepositoryEvent from) {
        return new GitHubWebhookTeamRemovedFromRepositoryEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender())
                .team(from.team());
    }

    public GitHubWebhookTeamRemovedFromRepositoryEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookTeamRemovedFromRepositoryEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookTeamRemovedFromRepositoryEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookTeamRemovedFromRepositoryEventBuilder repository(final GitHubWebhookRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookTeamRemovedFromRepositoryEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookTeamRemovedFromRepositoryEventBuilder team(final GitHubWebhookTeam team) {
        this.team = team;
        return this;
    }

    public GitHubWebhookTeamRemovedFromRepositoryEvent build() {
        return new GitHubWebhookTeamRemovedFromRepositoryEvent(enterprise, installation, organization, repository, sender, team);
    }
}
