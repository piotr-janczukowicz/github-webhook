package io.github.piotr_janczukowicz.github.webhook.workflowjob;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDeployment;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookWorkflowJobCompletedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;
    private GitHubWebhookWorkflowJob workflowJob;
    private GitHubWebhookDeployment deployment;

    private GitHubWebhookWorkflowJobCompletedEventBuilder() {}

    public static GitHubWebhookWorkflowJobCompletedEventBuilder builder() {
        return new GitHubWebhookWorkflowJobCompletedEventBuilder();
    }

    public static GitHubWebhookWorkflowJobCompletedEventBuilder builder(final GitHubWebhookWorkflowJobCompletedEvent from) {
        return new GitHubWebhookWorkflowJobCompletedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender())
                .workflowJob(from.workflowJob())
                .deployment(from.deployment());
    }

    public GitHubWebhookWorkflowJobCompletedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookWorkflowJobCompletedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookWorkflowJobCompletedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookWorkflowJobCompletedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookWorkflowJobCompletedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookWorkflowJobCompletedEventBuilder workflowJob(final GitHubWebhookWorkflowJob workflowJob) {
        this.workflowJob = workflowJob;
        return this;
    }

    public GitHubWebhookWorkflowJobCompletedEventBuilder deployment(final GitHubWebhookDeployment deployment) {
        this.deployment = deployment;
        return this;
    }

    public GitHubWebhookWorkflowJobCompletedEvent build() {
        return new GitHubWebhookWorkflowJobCompletedEvent(enterprise, installation, organization, repository, sender, workflowJob, deployment);
    }
}
