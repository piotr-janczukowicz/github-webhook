package io.github.piotr_janczukowicz.github.webhook.workflowjob;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDeployment;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookWorkflowJobWaitingEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;
    private GitHubWebhookWorkflowJobWaitingWorkflowJob workflowJob;
    private GitHubWebhookDeployment deployment;

    private GitHubWebhookWorkflowJobWaitingEventBuilder() {}

    public static GitHubWebhookWorkflowJobWaitingEventBuilder builder() {
        return new GitHubWebhookWorkflowJobWaitingEventBuilder();
    }

    public static GitHubWebhookWorkflowJobWaitingEventBuilder builder(final GitHubWebhookWorkflowJobWaitingEvent from) {
        return new GitHubWebhookWorkflowJobWaitingEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender())
                .workflowJob(from.workflowJob())
                .deployment(from.deployment());
    }

    public GitHubWebhookWorkflowJobWaitingEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookWorkflowJobWaitingEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookWorkflowJobWaitingEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookWorkflowJobWaitingEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookWorkflowJobWaitingEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookWorkflowJobWaitingEventBuilder workflowJob(final GitHubWebhookWorkflowJobWaitingWorkflowJob workflowJob) {
        this.workflowJob = workflowJob;
        return this;
    }

    public GitHubWebhookWorkflowJobWaitingEventBuilder deployment(final GitHubWebhookDeployment deployment) {
        this.deployment = deployment;
        return this;
    }

    public GitHubWebhookWorkflowJobWaitingEvent build() {
        return new GitHubWebhookWorkflowJobWaitingEvent(enterprise, installation, organization, repository, sender, workflowJob, deployment);
    }
}
