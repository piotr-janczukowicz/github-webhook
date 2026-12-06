package io.github.piotr_janczukowicz.github.webhook.projectcard;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookProjectCardCreatedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookProjectCard projectCard;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookProjectCardCreatedEventBuilder() {}

    public static GitHubWebhookProjectCardCreatedEventBuilder builder() {
        return new GitHubWebhookProjectCardCreatedEventBuilder();
    }

    public static GitHubWebhookProjectCardCreatedEventBuilder builder(final GitHubWebhookProjectCardCreatedEvent from) {
        return new GitHubWebhookProjectCardCreatedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .projectCard(from.projectCard())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookProjectCardCreatedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookProjectCardCreatedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookProjectCardCreatedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookProjectCardCreatedEventBuilder projectCard(final GitHubWebhookProjectCard projectCard) {
        this.projectCard = projectCard;
        return this;
    }

    public GitHubWebhookProjectCardCreatedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookProjectCardCreatedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookProjectCardCreatedEvent build() {
        return new GitHubWebhookProjectCardCreatedEvent(enterprise, installation, organization, projectCard, repository, sender);
    }
}
