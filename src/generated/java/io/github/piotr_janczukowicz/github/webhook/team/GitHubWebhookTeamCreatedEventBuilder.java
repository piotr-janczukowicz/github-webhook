package io.github.piotr_janczukowicz.github.webhook.team;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookTeamCreatedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookRepository repository;
    private GitHubWebhookSimpleUser sender;
    private GitHubWebhookTeam team;

    private GitHubWebhookTeamCreatedEventBuilder() {}

    public static GitHubWebhookTeamCreatedEventBuilder builder() {
        return new GitHubWebhookTeamCreatedEventBuilder();
    }

    public static GitHubWebhookTeamCreatedEventBuilder builder(final GitHubWebhookTeamCreatedEvent from) {
        return new GitHubWebhookTeamCreatedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender())
                .team(from.team());
    }

    public GitHubWebhookTeamCreatedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookTeamCreatedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookTeamCreatedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookTeamCreatedEventBuilder repository(final GitHubWebhookRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookTeamCreatedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookTeamCreatedEventBuilder team(final GitHubWebhookTeam team) {
        this.team = team;
        return this;
    }

    public GitHubWebhookTeamCreatedEvent build() {
        return new GitHubWebhookTeamCreatedEvent(enterprise, installation, organization, repository, sender, team);
    }
}
