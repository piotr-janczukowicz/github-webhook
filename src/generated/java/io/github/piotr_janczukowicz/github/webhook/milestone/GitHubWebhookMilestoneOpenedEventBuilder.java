package io.github.piotr_janczukowicz.github.webhook.milestone;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookMilestoneOpenedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookMilestoneOpenedMilestone milestone;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookMilestoneOpenedEventBuilder() {}

    public static GitHubWebhookMilestoneOpenedEventBuilder builder() {
        return new GitHubWebhookMilestoneOpenedEventBuilder();
    }

    public static GitHubWebhookMilestoneOpenedEventBuilder builder(final GitHubWebhookMilestoneOpenedEvent from) {
        return new GitHubWebhookMilestoneOpenedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .milestone(from.milestone())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookMilestoneOpenedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookMilestoneOpenedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookMilestoneOpenedEventBuilder milestone(final GitHubWebhookMilestoneOpenedMilestone milestone) {
        this.milestone = milestone;
        return this;
    }

    public GitHubWebhookMilestoneOpenedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookMilestoneOpenedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookMilestoneOpenedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookMilestoneOpenedEvent build() {
        return new GitHubWebhookMilestoneOpenedEvent(enterprise, installation, milestone, organization, repository, sender);
    }
}
