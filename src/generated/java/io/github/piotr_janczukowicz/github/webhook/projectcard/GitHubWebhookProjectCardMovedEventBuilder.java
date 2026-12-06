package io.github.piotr_janczukowicz.github.webhook.projectcard;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookProjectCardMovedEventBuilder {

    private GitHubWebhookProjectCardMovedChanges changes;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookProjectCardMovedProjectCard projectCard;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookProjectCardMovedEventBuilder() {}

    public static GitHubWebhookProjectCardMovedEventBuilder builder() {
        return new GitHubWebhookProjectCardMovedEventBuilder();
    }

    public static GitHubWebhookProjectCardMovedEventBuilder builder(final GitHubWebhookProjectCardMovedEvent from) {
        return new GitHubWebhookProjectCardMovedEventBuilder()
                .changes(from.changes())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .projectCard(from.projectCard())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookProjectCardMovedEventBuilder changes(final GitHubWebhookProjectCardMovedChanges changes) {
        this.changes = changes;
        return this;
    }

    public GitHubWebhookProjectCardMovedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookProjectCardMovedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookProjectCardMovedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookProjectCardMovedEventBuilder projectCard(final GitHubWebhookProjectCardMovedProjectCard projectCard) {
        this.projectCard = projectCard;
        return this;
    }

    public GitHubWebhookProjectCardMovedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookProjectCardMovedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookProjectCardMovedEvent build() {
        return new GitHubWebhookProjectCardMovedEvent(changes, enterprise, installation, organization, projectCard, repository, sender);
    }
}
