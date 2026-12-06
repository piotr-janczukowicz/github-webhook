package io.github.piotr_janczukowicz.github.webhook.projectcard;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookProjectCardEditedEventBuilder {

    private GitHubWebhookProjectCardEditedChanges changes;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookProjectCard projectCard;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookProjectCardEditedEventBuilder() {}

    public static GitHubWebhookProjectCardEditedEventBuilder builder() {
        return new GitHubWebhookProjectCardEditedEventBuilder();
    }

    public static GitHubWebhookProjectCardEditedEventBuilder builder(final GitHubWebhookProjectCardEditedEvent from) {
        return new GitHubWebhookProjectCardEditedEventBuilder()
                .changes(from.changes())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .projectCard(from.projectCard())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookProjectCardEditedEventBuilder changes(final GitHubWebhookProjectCardEditedChanges changes) {
        this.changes = changes;
        return this;
    }

    public GitHubWebhookProjectCardEditedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookProjectCardEditedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookProjectCardEditedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookProjectCardEditedEventBuilder projectCard(final GitHubWebhookProjectCard projectCard) {
        this.projectCard = projectCard;
        return this;
    }

    public GitHubWebhookProjectCardEditedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookProjectCardEditedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookProjectCardEditedEvent build() {
        return new GitHubWebhookProjectCardEditedEvent(changes, enterprise, installation, organization, projectCard, repository, sender);
    }
}
