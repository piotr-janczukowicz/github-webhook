package io.github.piotr_janczukowicz.github.webhook.projectcard;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookProjectCardDeletedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookProjectCardDeletedProjectCard projectCard;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookProjectCardDeletedEventBuilder() {}

    public static GitHubWebhookProjectCardDeletedEventBuilder builder() {
        return new GitHubWebhookProjectCardDeletedEventBuilder();
    }

    public static GitHubWebhookProjectCardDeletedEventBuilder builder(final GitHubWebhookProjectCardDeletedEvent from) {
        return new GitHubWebhookProjectCardDeletedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .projectCard(from.projectCard())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookProjectCardDeletedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookProjectCardDeletedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookProjectCardDeletedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookProjectCardDeletedEventBuilder projectCard(final GitHubWebhookProjectCardDeletedProjectCard projectCard) {
        this.projectCard = projectCard;
        return this;
    }

    public GitHubWebhookProjectCardDeletedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookProjectCardDeletedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookProjectCardDeletedEvent build() {
        return new GitHubWebhookProjectCardDeletedEvent(enterprise, installation, organization, projectCard, repository, sender);
    }
}
