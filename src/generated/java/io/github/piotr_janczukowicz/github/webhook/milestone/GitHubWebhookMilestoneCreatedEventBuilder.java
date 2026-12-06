package io.github.piotr_janczukowicz.github.webhook.milestone;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookMilestoneCreatedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookMilestoneOpenedMilestone milestone;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookMilestoneCreatedEventBuilder() {}

    public static GitHubWebhookMilestoneCreatedEventBuilder builder() {
        return new GitHubWebhookMilestoneCreatedEventBuilder();
    }

    public static GitHubWebhookMilestoneCreatedEventBuilder builder(final GitHubWebhookMilestoneCreatedEvent from) {
        return new GitHubWebhookMilestoneCreatedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .milestone(from.milestone())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookMilestoneCreatedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookMilestoneCreatedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookMilestoneCreatedEventBuilder milestone(final GitHubWebhookMilestoneOpenedMilestone milestone) {
        this.milestone = milestone;
        return this;
    }

    public GitHubWebhookMilestoneCreatedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookMilestoneCreatedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookMilestoneCreatedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookMilestoneCreatedEvent build() {
        return new GitHubWebhookMilestoneCreatedEvent(enterprise, installation, milestone, organization, repository, sender);
    }
}
