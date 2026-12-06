package io.github.piotr_janczukowicz.github.webhook.team;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookTeamAddedToRepositoryEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookRepository repository;
    private GitHubWebhookSimpleUser sender;
    private GitHubWebhookTeam team;

    private GitHubWebhookTeamAddedToRepositoryEventBuilder() {}

    public static GitHubWebhookTeamAddedToRepositoryEventBuilder builder() {
        return new GitHubWebhookTeamAddedToRepositoryEventBuilder();
    }

    public static GitHubWebhookTeamAddedToRepositoryEventBuilder builder(final GitHubWebhookTeamAddedToRepositoryEvent from) {
        return new GitHubWebhookTeamAddedToRepositoryEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender())
                .team(from.team());
    }

    public GitHubWebhookTeamAddedToRepositoryEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookTeamAddedToRepositoryEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookTeamAddedToRepositoryEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookTeamAddedToRepositoryEventBuilder repository(final GitHubWebhookRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookTeamAddedToRepositoryEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookTeamAddedToRepositoryEventBuilder team(final GitHubWebhookTeam team) {
        this.team = team;
        return this;
    }

    public GitHubWebhookTeamAddedToRepositoryEvent build() {
        return new GitHubWebhookTeamAddedToRepositoryEvent(enterprise, installation, organization, repository, sender, team);
    }
}
