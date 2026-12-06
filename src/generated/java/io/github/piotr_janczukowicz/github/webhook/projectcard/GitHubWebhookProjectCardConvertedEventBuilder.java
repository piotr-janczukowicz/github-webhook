package io.github.piotr_janczukowicz.github.webhook.projectcard;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookProjectCardConvertedEventBuilder {

    private GitHubWebhookProjectCardConvertedChanges changes;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookProjectCard projectCard;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookProjectCardConvertedEventBuilder() {}

    public static GitHubWebhookProjectCardConvertedEventBuilder builder() {
        return new GitHubWebhookProjectCardConvertedEventBuilder();
    }

    public static GitHubWebhookProjectCardConvertedEventBuilder builder(final GitHubWebhookProjectCardConvertedEvent from) {
        return new GitHubWebhookProjectCardConvertedEventBuilder()
                .changes(from.changes())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .projectCard(from.projectCard())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookProjectCardConvertedEventBuilder changes(final GitHubWebhookProjectCardConvertedChanges changes) {
        this.changes = changes;
        return this;
    }

    public GitHubWebhookProjectCardConvertedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookProjectCardConvertedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookProjectCardConvertedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookProjectCardConvertedEventBuilder projectCard(final GitHubWebhookProjectCard projectCard) {
        this.projectCard = projectCard;
        return this;
    }

    public GitHubWebhookProjectCardConvertedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookProjectCardConvertedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookProjectCardConvertedEvent build() {
        return new GitHubWebhookProjectCardConvertedEvent(changes, enterprise, installation, organization, projectCard, repository, sender);
    }
}
