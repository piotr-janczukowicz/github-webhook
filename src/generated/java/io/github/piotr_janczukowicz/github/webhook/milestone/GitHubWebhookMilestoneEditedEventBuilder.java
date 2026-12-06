package io.github.piotr_janczukowicz.github.webhook.milestone;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookMilestone;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookMilestoneEditedEventBuilder {

    private GitHubWebhookMilestoneEditedChanges changes;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookMilestone milestone;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookMilestoneEditedEventBuilder() {}

    public static GitHubWebhookMilestoneEditedEventBuilder builder() {
        return new GitHubWebhookMilestoneEditedEventBuilder();
    }

    public static GitHubWebhookMilestoneEditedEventBuilder builder(final GitHubWebhookMilestoneEditedEvent from) {
        return new GitHubWebhookMilestoneEditedEventBuilder()
                .changes(from.changes())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .milestone(from.milestone())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookMilestoneEditedEventBuilder changes(final GitHubWebhookMilestoneEditedChanges changes) {
        this.changes = changes;
        return this;
    }

    public GitHubWebhookMilestoneEditedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookMilestoneEditedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookMilestoneEditedEventBuilder milestone(final GitHubWebhookMilestone milestone) {
        this.milestone = milestone;
        return this;
    }

    public GitHubWebhookMilestoneEditedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookMilestoneEditedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookMilestoneEditedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookMilestoneEditedEvent build() {
        return new GitHubWebhookMilestoneEditedEvent(changes, enterprise, installation, milestone, organization, repository, sender);
    }
}
