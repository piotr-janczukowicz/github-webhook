package io.github.piotr_janczukowicz.github.webhook.teamadd;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookTeamAddEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;
    private GitHubWebhookTeam team;

    private GitHubWebhookTeamAddEventBuilder() {}

    public static GitHubWebhookTeamAddEventBuilder builder() {
        return new GitHubWebhookTeamAddEventBuilder();
    }

    public static GitHubWebhookTeamAddEventBuilder builder(final GitHubWebhookTeamAddEvent from) {
        return new GitHubWebhookTeamAddEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender())
                .team(from.team());
    }

    public GitHubWebhookTeamAddEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookTeamAddEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookTeamAddEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookTeamAddEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookTeamAddEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookTeamAddEventBuilder team(final GitHubWebhookTeam team) {
        this.team = team;
        return this;
    }

    public GitHubWebhookTeamAddEvent build() {
        return new GitHubWebhookTeamAddEvent(enterprise, installation, organization, repository, sender, team);
    }
}
