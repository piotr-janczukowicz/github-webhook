package io.github.piotr_janczukowicz.github.webhook.project;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookProjectEditedEventBuilder {

    private GitHubWebhookProjectEditedChanges changes;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookProject project;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookProjectEditedEventBuilder() {}

    public static GitHubWebhookProjectEditedEventBuilder builder() {
        return new GitHubWebhookProjectEditedEventBuilder();
    }

    public static GitHubWebhookProjectEditedEventBuilder builder(final GitHubWebhookProjectEditedEvent from) {
        return new GitHubWebhookProjectEditedEventBuilder()
                .changes(from.changes())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .project(from.project())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookProjectEditedEventBuilder changes(final GitHubWebhookProjectEditedChanges changes) {
        this.changes = changes;
        return this;
    }

    public GitHubWebhookProjectEditedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookProjectEditedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookProjectEditedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookProjectEditedEventBuilder project(final GitHubWebhookProject project) {
        this.project = project;
        return this;
    }

    public GitHubWebhookProjectEditedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookProjectEditedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookProjectEditedEvent build() {
        return new GitHubWebhookProjectEditedEvent(changes, enterprise, installation, organization, project, repository, sender);
    }
}
